package co.istad.ite_database.features.product.dto;

import jakarta.validation.constraints.*;
import lombok.Builder;

import java.math.BigDecimal;
@Builder
public record CreateProductRequest(
        @NotBlank(message = "pls Enter product Name!")
        @Size(max = 255)
        String name,
        @NotBlank(message = "pls Enter product description!")
        @Size(max = 500)
        String description,
        @NotBlank(message = "pls Enter product thumbnail!")
        @NotNull
        String thumbnail,
        @NotNull
        @Min(0)
        BigDecimal unitPrice,
        @NotNull(message = "qty is required")
        @Min(0)
        Integer quantity,
        @NotNull
        @Positive
        Integer categoryId
) {
}
