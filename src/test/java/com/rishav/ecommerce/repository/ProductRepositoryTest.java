package com.rishav.ecommerce.repository;

import com.rishav.ecommerce.model.Category;
import com.rishav.ecommerce.model.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
public class ProductRepositoryTest {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private TestEntityManager entityManager;

    private Product product1;
    private Product product2;
    private Category category1;
    private Category category2;

    @BeforeEach
    void setup() {
        category1 = Category.builder()
                .categoryName("Electronics")
                .build();

        category2 = Category.builder()
                .categoryName("Fashion")
                .build();
        entityManager.persist(category1);
        entityManager.persist(category2);

        product1 = Product.builder()
                .productName("Iphone 16")
                .productDesc("Iphone 16 4Gb RAM 128 GB Black")
                .quantity(10L)
                .price(62000D)
                .category(category1)
                .build();

        product2 = Product.builder()
                .productName("Levis Jeans")
                .productDesc("Black Jeans Size 32")
                .quantity(5L)
                .price(2000D)
                .category(category2)
                .build();

        entityManager.persist(product1);
        entityManager.persist(product2);
    }

    @Test
    void saveProduct() {
        Product product = Product.builder()
                .productName("Macbook M4")
                .productDesc("Apple Macbook M4")
                .quantity(19L)
                .price(122000D)
                .category(category1)
                .build();

        Product savedProduct = productRepository.save(product);

        assertNotNull(savedProduct);

        assertNotNull(savedProduct.getProductId());

        assertEquals("Macbook M4", savedProduct.getProductName());
    }

    @Test
    void fetchALlProduct(){
        List<Product> products = productRepository.findAll();

        assertEquals(2, products.size());
    }

    @Test
    void updateProductDetails(){
        product1.setProductName("Iphone 16 Pro");
        Product product = productRepository.save(product1);
        assertEquals("Iphone 16 Pro", product.getProductName());
    }

    @Test
    void deleteProduct(){
        productRepository.deleteById(product1.getProductId());

        Optional<Product> deletedProduct = productRepository.findById(product1.getProductId());

        assertTrue(deletedProduct.isEmpty());
    }

}
