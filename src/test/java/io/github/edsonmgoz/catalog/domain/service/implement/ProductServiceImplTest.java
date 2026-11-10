package io.github.edsonmgoz.catalog.domain.service.implement;

import io.github.edsonmgoz.catalog.data.repository.ProductRepository;
import io.github.edsonmgoz.catalog.domain.entity.Product;
import io.github.edsonmgoz.catalog.domain.mapper.ProductMapper;
import io.github.edsonmgoz.catalog.exception.ProductNotFoundException;
import io.github.edsonmgoz.catalog.presentation.request.ProductRequest;
import io.github.edsonmgoz.catalog.presentation.response.ProductResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.then;

@ExtendWith(MockitoExtension.class)
class ProductServiceImplTest {

    @Mock
    private ProductRepository productRepository;

    private ProductServiceImpl productService;

    @BeforeEach
    void setUp() {
        productService = new ProductServiceImpl(productRepository, new ProductMapper());
    }

    private static Product existingProduct() {
        Product product = new Product();
        product.setId(1L);
        product.setName("Monitor 4K");
        product.setPrice(new BigDecimal("450.00"));
        product.setStock(8);
        return product;
    }

    @Test
    void lanzaExcepcionCuandoElProductoNoExiste() {
        given(productRepository.findById(99L)).willReturn(Optional.empty());

        assertThatThrownBy(() -> productService.findById(99L))
                .isInstanceOf(ProductNotFoundException.class)
                .hasMessage("No se encontró el producto con id 99");
    }

    @Test
    void actualizaLosCamposDelProducto() {
        ProductRequest request = new ProductRequest();
        request.setName("Monitor 4K HDR");
        request.setPrice(new BigDecimal("499.90"));
        request.setStock(5);
        request.setActive(false);
        given(productRepository.findById(1L)).willReturn(Optional.of(existingProduct()));
        given(productRepository.saveAndFlush(any(Product.class))).willAnswer(invocation -> invocation.getArgument(0));

        ProductResponse updated = productService.update(1L, request);

        assertThat(updated.name()).isEqualTo("Monitor 4K HDR");
        assertThat(updated.price()).isEqualByComparingTo("499.90");
        assertThat(updated.stock()).isEqualTo(5);
        assertThat(updated.active()).isFalse();
    }

    @Test
    void eliminaUnProductoExistente() {
        Product product = existingProduct();
        given(productRepository.findById(1L)).willReturn(Optional.of(product));

        productService.delete(1L);

        then(productRepository).should().delete(product);
    }
}
