package co.istad.ite_database.features.product.dto;

import co.istad.ite_database.features.category.dto.CategorySnippetResponse;

import java.math.BigDecimal;

public record ProductResponse(
        String code,
        String slug,
        String name,
        String description,
        String thumbnail,
        BigDecimal unitPrice,
        Integer quantity,
        Boolean isAvailable,
        CategorySnippetResponse categorySnippetResponse
) {
}
