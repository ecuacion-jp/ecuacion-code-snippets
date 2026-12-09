package jp.ecuacion.codesnippets.springboot.order;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.time.LocalDate;
import java.util.List;
import jp.ecuacion.lib.validation.constraints.LessThanOrEqualTo;

@LessThanOrEqualTo(propertyPath = "orderDate", baselinePropertyPath = "deliveryDate")
public record OrderRequest(
    @NotEmpty String customerName,
    LocalDate orderDate,
    LocalDate deliveryDate,
    @Valid Address shippingAddress,
    @Valid @NotEmpty List<OrderLine> lines) {
}
