package co.istad.ite_database.features.product;

import co.istad.ite_database.features.product.dto.CreateProductRequest;
import co.istad.ite_database.features.product.dto.ProductResponse;
import org.mapstruct.Mapper;
import org.springframework.web.bind.annotation.Mapping;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    Product mapCreateProductRequestToProduct(CreateProductRequest createProductRequest);

    ProductResponse mapProductToProductResponse(Product product);

}

