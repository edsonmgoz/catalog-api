package io.github.edsonmgoz.catalog.domain.mapper;

import io.github.edsonmgoz.catalog.domain.entity.Product;
import io.github.edsonmgoz.catalog.presentation.request.ProductRequest;
import io.github.edsonmgoz.catalog.presentation.response.ProductResponse;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public Product toEntity(ProductRequest request) {
        return apply(request, new Product());
    }

    public void updateEntity(ProductRequest request, Product product) {
        apply(request, product);
    }

    public ProductResponse toResponse(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getStock(),
                product.isActive(),
                product.getCreatedAt(),
                product.getUpdatedAt()
        );
    }

    private Product apply(ProductRequest request, Product product) {
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setStock(request.getStock());
        product.setActive(request.isActive());
        return product;
    }
}
