package jp.ecuacion.codesnippets.springboot.order;

import jakarta.validation.ConstraintViolationException;
import java.util.List;
import jp.ecuacion.lib.core.util.ExceptionUtil;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Returns the validation errors of the request body as JSON.
 *
 * <p>{@code errors} has the path of each field and the message without item names,
 *     for a client which shows the message next to the field.
 *     {@code messages} has the messages with item names (registered as global errors
 *     by {@code add-field-error-messages-to-global-errors=true}), for a client which shows them in a list.</p>
 *
 * <p>The violations validated in the logic (like in a service) come as
 *     {@link ConstraintViolationException}, whose messages are built by {@link ExceptionUtil}
 *     in the locale of the request.</p>
 */
@RestControllerAdvice
public class ValidationErrorHandler {

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<ErrorResponse> handle(MethodArgumentNotValidException ex) {
    BindingResult result = ex.getBindingResult();
    List<FieldErrorItem> errors = result.getFieldErrors().stream()
        .map(e -> new FieldErrorItem(e.getField(), e.getDefaultMessage())).toList();
    List<String> messages =
        result.getGlobalErrors().stream().map(ObjectError::getDefaultMessage).toList();
    return ResponseEntity.badRequest().body(new ErrorResponse(errors, messages));
  }

  @ExceptionHandler(ConstraintViolationException.class)
  public ResponseEntity<ErrorResponse> handle(ConstraintViolationException ex) {
    List<String> messages =
        ExceptionUtil.getMessageList(ex, LocaleContextHolder.getLocale(), true);
    return ResponseEntity.badRequest().body(new ErrorResponse(List.of(), messages));
  }

  /** Is an error of a field. */
  public record FieldErrorItem(String field, String message) {
  }

  /** Is the body of the response. */
  public record ErrorResponse(List<FieldErrorItem> errors, List<String> messages) {
  }
}
