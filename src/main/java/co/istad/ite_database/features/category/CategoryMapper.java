package co.istad.ite_database.features.category;

import co.istad.ite_database.features.category.dto.CategoryResponse;
import co.istad.ite_database.features.category.dto.CreateCategoryRequest;
import co.istad.ite_database.features.category.dto.UpdateCategoryRequest;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    Category mapCreateCategoryRequestToCategory(CreateCategoryRequest createCategoryRequest);

    CategoryResponse mapCategoryToCategoryResponse(Category category);

    void mapUpdateCategoryFromRequestToUpdateCategoryResponse(UpdateCategoryRequest updateCategoryRequest,@MappingTarget Category category);
}
