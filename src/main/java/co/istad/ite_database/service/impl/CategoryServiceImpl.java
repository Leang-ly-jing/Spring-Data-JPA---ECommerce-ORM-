package co.istad.ite_database.service.impl;

import co.istad.ite_database.domain.Category;
import co.istad.ite_database.dto.CategoryResponse;
import co.istad.ite_database.dto.CreateCategoryRequest;
import co.istad.ite_database.dto.UpdateCategoryRequest;
import co.istad.ite_database.mapper.CategoryMapper;
import co.istad.ite_database.repository.CategoryRepository;
import co.istad.ite_database.service.CategoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
@Slf4j
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;




    @Override
    public CategoryResponse createNewCategory(CreateCategoryRequest createCategoryRequest) {

        log.info("Create New Category : {}",createCategoryRequest);

        //validate category name
        Boolean isExisting = categoryRepository.existsByName(createCategoryRequest.name());

        if (isExisting){
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Category has already been used"
            );
        }
        //validate parent category
        Category parentCategory = null;
        if (createCategoryRequest.parentCategoryId() != null){
            parentCategory = categoryRepository.findById(createCategoryRequest.parentCategoryId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                            "Parent Category has not been found"));
        }

        Category category = categoryMapper.mapCreateCategoryRequestToCategory(createCategoryRequest);
        category.setIsDelete(false);
        category.setParentCategory(parentCategory);
        category = categoryRepository.save(category);

        return  categoryMapper.mapCategoryToCategoryResponse(category);
    }

    @Override
    public Page<CategoryResponse> getCategoryByPagination(Integer pageNumber, Integer pageSize) {
        //create pageable object
        Pageable pageable = PageRequest.of(pageNumber,pageSize);
        return categoryRepository.findByIsDeleteFalse(pageable) //take data from database
                .map(categoryMapper::mapCategoryToCategoryResponse);
    }

    @Override
    public CategoryResponse getCategoryById(Integer id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Category has not been found"));
        return categoryMapper.mapCategoryToCategoryResponse(category);
    }

    @Override
    public Page<CategoryResponse> getSubcategoryByParentCategoryId(Integer parentCategoryId, Integer pageNumber, Integer pageSize) {
        Pageable pageable = PageRequest.of(pageNumber, pageSize);
        return categoryRepository.findCategoriesByParentCategoryId(parentCategoryId, pageable)
                .map(categoryMapper::mapCategoryToCategoryResponse);
    }

    @Override
    public void hardDeleteCategoryById(Integer id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Category has not been found"));
        categoryRepository.delete(category);
    }

    @Override
    public void softDeleteCategoryById(Integer id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Category has not been found"));
        category.setIsDelete(true);
        categoryRepository.save(category);
    }

    @Override
    public CategoryResponse updateCategoryById(Integer id, UpdateCategoryRequest updateCategoryRequest) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Category has not been found"));
        categoryMapper.mapUpdateCategoryFromRequestToUpdateCategoryResponse(updateCategoryRequest, category);
        return categoryMapper.mapCategoryToCategoryResponse(categoryRepository.save(category));
    }

}
