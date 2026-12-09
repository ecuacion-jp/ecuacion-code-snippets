package jp.ecuacion.codesnippets.springboot.order;

import jakarta.validation.constraints.NotEmpty;

public record Address(@NotEmpty String postalCode, @NotEmpty String city) {
}
