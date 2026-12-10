package jp.ecuacion.codesnippets.springboot.order;

import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

/**
 * Validates the request in the service, by Spring's method validation
 *     ({@code @Validated} on the class and {@code @Valid} on the parameter).
 *
 * <p>It throws {@code ConstraintViolationException}, the same as validating it yourself:</p>
 *
 * <pre>{@code
 * var violations = validator.validate(request);
 * if (!violations.isEmpty()) {
 *   throw new ConstraintViolationException(violations);
 * }
 * }</pre>
 */
@Service
@Validated
public class OrderService {

  public void place(@Valid OrderRequest request) {
    // ...
  }
}
