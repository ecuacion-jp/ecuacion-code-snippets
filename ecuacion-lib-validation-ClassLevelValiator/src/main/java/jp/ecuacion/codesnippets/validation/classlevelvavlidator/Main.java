package jp.ecuacion.codesnippets.validation.classlevelvavlidator;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import java.time.LocalDate;
import java.time.LocalDateTime;
import jp.ecuacion.lib.core.exception.ConstraintViolationExceptionWithParameters;
import jp.ecuacion.lib.core.jakartavalidation.constraintvalidator.CreateMultipleConstraintViolationsConstraintValidatorFactory;
import jp.ecuacion.lib.core.util.ExceptionUtil;
import jp.ecuacion.lib.core.violation.Violations;
import jp.ecuacion.lib.core.violation.Violations.MessageParameters;

public class Main {

  private static Validator validator = Validation.buildDefaultValidatorFactory().getValidator();

  private static Validator multipleValidator = Validation.byDefaultProvider().configure()
      .constraintValidatorFactory(
          new CreateMultipleConstraintViolationsConstraintValidatorFactory())
      .buildValidatorFactory().getValidator();

  public static void main(String... args) {
    ValidationMessages_propertiesの使用();
    ExceptionUtilを使用したメッセージ出力();
    項目名の表示();
    propertyPathの指定_階層のあるpropertyPath();
    propertyPathの指定_ExceptionUtilによるメッセージ出力();
    propertyPathの指定_itemNamePathの表示();
    propertyPathの指定_項目名の表示();
    getPropertyPathでフィールドを指定する方法();
  }

  private static void ValidationMessages_propertiesの使用() {
    LocalDate date = LocalDate.of(2026, 1, 1);
    var project = new ProjectWithMessageKey("some project", date, date);

    for (ConstraintViolation<?> v : validator.validate(project)) {
      System.out.println(v.getMessage());
    }
  }

  private static void ExceptionUtilを使用したメッセージ出力() {
    LocalDate date = LocalDate.of(2026, 1, 1);
    var project = new Project("some project", date, date);

    var set = validator.validate(project);
    for (String message : ExceptionUtil.getMessageList(set)) {
      System.out.println(message);
    }
  }

  private static void 項目名の表示() {
    LocalDate date = LocalDate.of(2026, 1, 1);
    var project = new Project("some project", date, date);

    var constraintViolations = validator.validate(project);
    for (String message : ExceptionUtil.getMessageList(constraintViolations, true)) {
      System.out.println(message);
    }
  }

  public static void propertyPathの指定_階層のあるpropertyPath() {
    var trip = new TripWithMessage(new Flight("NH001", LocalDateTime.of(2026, 5, 5, 10, 0)),
        new Flight("NH002", LocalDateTime.of(2026, 5, 3, 18, 0)));

    var constraintViolations = validator.validate(trip);
    for (var cv : constraintViolations) {
      System.out.println(cv.getMessage());
    }
  }

  private static void propertyPathの指定_ExceptionUtilによるメッセージ出力() {
    Trip trip = new Trip(new Flight("NH001", LocalDateTime.of(2026, 5, 5, 10, 0)),
        new Flight("NH002", LocalDateTime.of(2026, 5, 3, 18, 0)));

    var set = validator.validate(trip);
    for (String message : ExceptionUtil.getMessageList(set)) {
      System.out.println(message);
    }
  }

  private static void propertyPathの指定_itemNamePathの表示() {
    Trip trip = new Trip(new Flight("NH001", LocalDateTime.of(2026, 5, 5, 10, 0)),
        new Flight("NH002", LocalDateTime.of(2026, 5, 3, 18, 0)));
    MessageParameters params = Violations.newMessageParameters().showsItemNamePath(true);

    try {
      var constraintViolations = validator.validate(trip);
      if (constraintViolations.size() > 0) {
        throw new ConstraintViolationExceptionWithParameters(constraintViolations, params);
      }

    } catch (ConstraintViolationException ex) {
      for (String message : ExceptionUtil.getMessageList(ex, false)) {
        System.out.println(message);
      }
    }
  }

  private static void propertyPathの指定_項目名の表示() {
    Trip trip = new Trip(new Flight("NH001", LocalDateTime.of(2026, 5, 5, 10, 0)),
        new Flight("NH002", LocalDateTime.of(2026, 5, 3, 18, 0)));
    MessageParameters params =
        Violations.newMessageParameters().showsItemName(true).showsItemNamePath(true);

    try {
      var constraintViolations = validator.validate(trip);
      if (constraintViolations.size() > 0) {
        throw new ConstraintViolationExceptionWithParameters(constraintViolations, params);
      }

    } catch (ConstraintViolationException ex) {
      for (String message : ExceptionUtil.getMessageList(ex, false)) {
        System.out.println(message);
      }
    }
  }

  private static void getPropertyPathでフィールドを指定する方法() {
    var trip = new TripWithMessage(new Flight("NH001", LocalDateTime.of(2026, 5, 5, 10, 0)),
        new Flight("NH002", LocalDateTime.of(2026, 5, 3, 18, 0)));

    for (ConstraintViolation<?> v : multipleValidator.validate(trip)) {
      System.out.println(v.getMessage() + "(propertyPath: " + v.getPropertyPath() + ")");
    }
  }
}
