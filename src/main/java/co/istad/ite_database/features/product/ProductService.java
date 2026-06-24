package co.istad.ite_database.features.product;

import co.istad.ite_database.features.product.dto.CreateProductRequest;
import co.istad.ite_database.features.product.dto.ProductResponse;
import org.springframework.data.domain.Page;

public interface ProductService {

    /*
     * Create a New Product
     *
     * */
    ProductResponse createNewProduct(CreateProductRequest createProductRequest);
    Page<ProductResponse> findAll(int pageNumber, int pageSize);
}
