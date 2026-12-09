package jp.ecuacion.codesnippets.springboot.order;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Positive;
import jp.ecuacion.lib.validation.constraints.NotEmptyWhen;

@NotEmptyWhen(propertyPath = "giftMessage", conditionPropertyPath = "gift",
    conditionValueBoolean = true)
public record OrderLine(@NotEmpty String productCode, @Positive int quantity, boolean gift,
    String giftMessage) {
}
