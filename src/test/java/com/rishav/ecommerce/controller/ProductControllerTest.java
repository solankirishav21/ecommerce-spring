package com.rishav.ecommerce.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rishav.ecommerce.model.Category;
import com.rishav.ecommerce.model.Product;
import com.rishav.ecommerce.service.ProductService;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;

import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;

import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProductController.class)
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProductService productService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void saveProduct() throws Exception {

        Category category = Category.builder()
                .categoryId(1L)
                .categoryName("Electronics")
                .build();

        Product product = Product.builder()
                .productId(1L)
                .productName("Iphone 16")
                .productDesc("Apple Iphone")
                .quantity(10L)
                .price(60000D)
                .category(category)
                .build();

        when(productService.saveProduct(product))
                .thenReturn(product);

        mockMvc.perform(post("/api/v1/product")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(product)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.productName")
                        .value("Iphone 16"));
    }

    @Test
    void getProducts() throws Exception {

        Category category = Category.builder()
                .categoryId(1L)
                .categoryName("Electronics")
                .build();

        Product product = Product.builder()
                .productId(1L)
                .productName("Iphone 16")
                .productDesc("Apple Iphone")
                .quantity(10L)
                .price(60000D)
                .category(category)
                .build();

        when(productService.getProducts())
                .thenReturn(List.of(product));

        mockMvc.perform(get("/api/v1/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].productName")
                        .value("Iphone 16"));
    }

    @Test
    void getProductById() throws Exception {

        Category category = Category.builder()
                .categoryId(1L)
                .categoryName("Electronics")
                .build();

        Product product = Product.builder()
                .productId(1L)
                .productName("Iphone 16")
                .productDesc("Apple Iphone")
                .quantity(10L)
                .price(60000D)
                .category(category)
                .build();

        when(productService.getProductById(1L))
                .thenReturn(product);

        mockMvc.perform(get("/api/v1/product/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.productName")
                        .value("Iphone 16"));
    }

    @Test
    void deleteProduct() throws Exception {

        mockMvc.perform(delete("/api/v1/product/1"))
                .andExpect(status().isOk());
    }
}