package co.istad.ite_database.mapper;

import co.istad.ite_database.domain.Category;
import co.istad.ite_database.dto.CategoryResponse;
import co.istad.ite_database.dto.CreateCategoryRequest;
import co.istad.ite_database.dto.UpdateCategoryRequest;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    Category mapCreateCategoryRequestToCategory(CreateCategoryRequest createCategoryRequest);

    CategoryResponse mapCategoryToCategoryResponse(Category category);

    void mapUpdateCategoryFromRequestToUpdateCategoryResponse(UpdateCategoryRequest updateCategoryRequest,@MappingTarget Category category);
}
