package co.istad.ite_database.features.product;

import co.istad.ite_database.features.category.Category;
import co.istad.ite_database.features.category.CategoryRepository;
import co.istad.ite_database.features.product.dto.CreateProductRequest;
import co.istad.ite_database.features.product.dto.ProductResponse;
import co.istad.ite_database.utils.GenerateUntil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductServiceImpl implements ProductService{
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ProductMapper productMapper;

    @Override
    public Page<ProductResponse> findAll(int pageNumber, int pageSize) {

        Sort sortById = Sort.by(Sort.Direction.DESC, "id");
        PageRequest pageRequest = PageRequest.of(pageNumber, pageSize, sortById);

        Page<Product> products = productRepository.findAll(pageRequest);

        return products.map(productMapper::mapProductToProductResponse);
    }

    @Override
    public ProductResponse createNewProduct(CreateProductRequest createProductRequest) {
        //Validate product name

        if (productRepository.existsByName(createProductRequest.name())){
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Product Name has Already been used");
        }
        //validate category id
        Category category = categoryRepository.findById(createProductRequest.categoryId())
                .orElseThrow(()->
                        new ResponseStatusException(HttpStatus.NOT_FOUND,"Category has not been found"));

        Product product = productMapper.mapCreateProductRequestToProduct(createProductRequest);
        product.setCategory(category);
        product.setCode(GenerateUntil.generateProductCode());
        product.setSlug(GenerateUntil.generateSlug(createProductRequest.name()));
        product.setIsAvailable(true);
        product.setIsDeleted(false);

        product = productRepository.save(product);


        return productMapper.mapProductToProductResponse(product);
    }
}
