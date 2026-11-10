package io.github.edsonmgoz.catalog.data.repository;

import io.github.edsonmgoz.catalog.domain.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
