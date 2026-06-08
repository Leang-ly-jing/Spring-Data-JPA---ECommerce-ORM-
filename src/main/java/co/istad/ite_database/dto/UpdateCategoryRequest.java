package co.istad.ite_database.dto;

public record UpdateCategoryRequest (
        String name,
        String icon,
        String description
){
}
