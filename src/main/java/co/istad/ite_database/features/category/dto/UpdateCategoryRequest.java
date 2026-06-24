package co.istad.ite_database.features.category.dto;

public record UpdateCategoryRequest (
        String name,
        String icon,
        String description
){
}
