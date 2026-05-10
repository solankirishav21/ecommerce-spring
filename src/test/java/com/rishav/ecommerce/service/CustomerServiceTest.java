package com.rishav.ecommerce.service;

import com.rishav.ecommerce.error.CustomerNotFoundException;
import com.rishav.ecommerce.model.Category;
import com.rishav.ecommerce.model.Customer;
import com.rishav.ecommerce.model.Product;
import com.rishav.ecommerce.repository.CustomerRepository;
import com.rishav.ecommerce.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CustomerServiceTest {

    @Mock
    private CustomerRepository customerRepository;

    @InjectMocks
    private CustomerServiceImpl customerService;

    private Customer customer;

    @BeforeEach
    void setup(){

        MockitoAnnotations.openMocks(this);

        customer = Customer.builder()
                .userId(1L)
                .name("Rishav")
                .email("abc@gmail.com")
                .address("Bangalore")
                .contactNo("9999999999")
                .build();
    }

    @Test
    void saveCustomer(){

        when(customerRepository.save(any(Customer.class)))
                .thenReturn(customer);

        Customer savedCustomer =
                customerService.saveCustomer(customer);

        assertNotNull(savedCustomer);

        assertEquals("Rishav",
                savedCustomer.getName());

        verify(customerRepository, times(1))
                .save(customer);
    }

    @Test
    void getCustomers(){

        when(customerRepository.findAll())
                .thenReturn(List.of(customer));

        List<Customer> customers =
                customerService.getCustomer();

        assertEquals(1, customers.size());

        verify(customerRepository, times(1))
                .findAll();
    }

    @Test
    void getCustomerById() throws CustomerNotFoundException {

        when(customerRepository.findById(1L))
                .thenReturn(Optional.of(customer));

        Customer foundCustomer =
                customerService.getCustomerById(1L);

        assertEquals("Rishav",
                foundCustomer.getName());
    }

    @Test
    void shouldThrowExceptionWhenCustomerNotFound(){

        when(customerRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(CustomerNotFoundException.class, () -> {
            customerService.getCustomerById(1L);
        });
    }

    @Test
    void updateCustomerDetails() throws CustomerNotFoundException {

        Customer updatedCustomer = Customer.builder()
                .name("Rahul")
                .email("rahul@gmail.com")
                .address("Delhi")
                .contactNo("8888888888")
                .build();

        when(customerRepository.findById(1L))
                .thenReturn(Optional.of(customer));

        when(customerRepository.save(any(Customer.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Customer result =
                customerService.updateCustomerDetails(1L, updatedCustomer);

        assertEquals("Rahul",
                result.getName());

        assertEquals("Delhi",
                result.getAddress());

        verify(customerRepository, times(1))
                .save(any(Customer.class));
    }

    @Test
    void deleteCustomer(){

        doNothing().when(customerRepository)
                .deleteById(1L);

        customerService.deleteCustomer(1L);

        verify(customerRepository, times(1))
                .deleteById(1L);
    }

    static class ProductServiceTest {

        @Mock
        private ProductRepository productRepository;

        @InjectMocks
        private ProductServiceImpl productService;

        private Product product;

        private Category category;

        @BeforeEach
        void setup(){

            MockitoAnnotations.openMocks(this);

            category = Category.builder()
                    .categoryId(1L)
                    .categoryName("Electronics")
                    .build();

            product = Product.builder()
                    .productId(1L)
                    .productName("Iphone 16")
                    .productDesc("Apple Iphone")
                    .quantity(10L)
                    .price(60000D)
                    .category(category)
                    .build();
        }

        @Test
        void saveProduct(){

            when(productRepository.save(any(Product.class)))
                    .thenReturn(product);

            Product savedProduct =
                    productService.saveProduct(product);

            assertNotNull(savedProduct);

            assertEquals("Iphone 16",
                    savedProduct.getProductName());

            verify(productRepository, times(1))
                    .save(product);
        }

        @Test
        void getProducts(){

            when(productRepository.findAll())
                    .thenReturn(List.of(product));

            List<Product> products =
                    productService.getProducts();

            assertEquals(1,
                    products.size());

            verify(productRepository, times(1))
                    .findAll();
        }

        @Test
        void getProductById() throws CustomerNotFoundException {

            when(productRepository.findById(1L))
                    .thenReturn(Optional.of(product));

            Product foundProduct =
                    productService.getProductById(1L);

            assertEquals("Iphone 16",
                    foundProduct.getProductName());
        }

        @Test
        void shouldThrowExceptionWhenProductNotFound(){

            when(productRepository.findById(1L))
                    .thenReturn(Optional.empty());

            assertThrows(CustomerNotFoundException.class, () -> {
                productService.getProductById(1L);
            });
        }

        @Test
        void updateProductDetails() throws CustomerNotFoundException {

            Product updatedProduct = Product.builder()
                    .productName("Iphone 16 Pro")
                    .productDesc("Apple Flagship")
                    .quantity(5L)
                    .price(75000D)
                    .category(category)
                    .build();

            when(productRepository.findById(1L))
                    .thenReturn(Optional.of(product));

            when(productRepository.save(any(Product.class)))
                    .thenAnswer(invocation -> invocation.getArgument(0));

            Product result =
                    productService.updateProductDetails(1L, updatedProduct);

            assertEquals("Iphone 16 Pro",
                    result.getProductName());

            assertEquals(5L,
                    result.getQuantity());

            assertEquals(75000D,
                    result.getPrice());

            verify(productRepository, times(1))
                    .save(any(Product.class));
        }

        @Test
        void deleteProduct() throws CustomerNotFoundException {

            when(productRepository.findById(1L))
                    .thenReturn(Optional.of(product));

            doNothing().when(productRepository)
                    .deleteById(1L);

            productService.deleteProduct(1L);

            verify(productRepository, times(1))
                    .deleteById(1L);
        }
    }
}