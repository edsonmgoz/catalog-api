package io.github.edsonmgoz.catalog.domain.service.interfaces;

import io.github.edsonmgoz.catalog.presentation.request.ProductRequest;
import io.github.edsonmgoz.catalog.presentation.response.ProductResponse;

import java.util.List;

public interface ProductService {

    List<ProductResponse> findAll();

    ProductResponse findById(Long id);

    ProductResponse create(ProductRequest request);

    ProductResponse update(Long id, ProductRequest request);

    void delete(Long id);
}
