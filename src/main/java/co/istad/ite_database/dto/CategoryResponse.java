package co.istad.ite_database.dto;

import lombok.Builder;

@Builder
public record CategoryResponse (
        Integer id,
        String name,
        String description,
        String icon,
        Boolean isDelete,
        CategoryResponse parentCategory
){
}
