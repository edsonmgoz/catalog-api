package io.github.edsonmgoz.catalog.presentation.controller;

import io.github.edsonmgoz.catalog.domain.service.interfaces.ProductService;
import io.github.edsonmgoz.catalog.exception.ProductNotFoundException;
import io.github.edsonmgoz.catalog.presentation.response.ProductResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProductController.class)
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProductService productService;

    private static ProductResponse sample() {
        Instant now = Instant.parse("2026-11-24T23:00:00Z");
        return new ProductResponse(1L, "Teclado mecánico", "Teclado con distribución en español",
                new BigDecimal("120.00"), 25, true, now, now);
    }

    @Test
    void listaLosProductos() throws Exception {
        given(productService.findAll()).willReturn(List.of(sample()));

        mockMvc.perform(get("/api/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].name").value("Teclado mecánico"))
                .andExpect(jsonPath("$[0].createdAt").value("2026-11-24T23:00:00Z"));
    }

    @Test
    void devuelve404CuandoElProductoNoExiste() throws Exception {
        given(productService.findById(99L)).willThrow(new ProductNotFoundException(99L));

        mockMvc.perform(get("/api/products/99"))
                .andExpect(status().isNotFound())
                .andExpect(content().contentType(MediaType.APPLICATION_PROBLEM_JSON))
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.detail").value("No se encontró el producto con id 99"))
                .andExpect(jsonPath("$.instance").value("/api/products/99"));
    }

    @Test
    void creaUnProductoYDevuelveSuUbicacion() throws Exception {
        given(productService.create(any())).willReturn(sample());

        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name": "Teclado mecánico", "price": 120.00, "stock": 25}
                                """))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "http://localhost/api/products/1"))
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void rechazaUnProductoConDatosInvalidos() throws Exception {
        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"price": -1, "stock": -5}
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(content().contentType(MediaType.APPLICATION_PROBLEM_JSON))
                .andExpect(jsonPath("$.errors.name").value("El nombre es obligatorio"))
                .andExpect(jsonPath("$.errors.price").exists())
                .andExpect(jsonPath("$.errors.stock").exists());
    }

    @Test
    void rechazaUnCuerpoQueNoEsJson() throws Exception {
        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\": "))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.detail").value("El cuerpo de la solicitud no es un JSON válido"));
    }

    @Test
    void devuelve500SinExponerDetallesInternos() throws Exception {
        given(productService.findAll()).willThrow(new IllegalStateException("conexión rechazada por db:5432"));

        mockMvc.perform(get("/api/products"))
                .andExpect(status().isInternalServerError())
                .andExpect(content().contentType(MediaType.APPLICATION_PROBLEM_JSON))
                .andExpect(jsonPath("$.detail").value("Ocurrió un error interno al procesar la solicitud"));
    }

    @Test
    void rechazaUnIdNoNumerico() throws Exception {
        mockMvc.perform(get("/api/products/abc"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.detail").value("El valor 'abc' no es válido para el parámetro 'id'"));
    }
}
