package co.istad.ite_database.features.order.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record OrderLineDto(
    @NotBlank(message = "Code is required")
    String code,
    @NotNull(message = "qty is required")
    Integer quantity,
    @NotBlank(message = "Price is required")
    BigDecimal unitPrice
) {
}
