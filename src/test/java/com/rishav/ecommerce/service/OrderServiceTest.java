package com.rishav.ecommerce.service;

import com.rishav.ecommerce.model.*;
import com.rishav.ecommerce.repository.CustomerRepository;
import com.rishav.ecommerce.repository.OrderRepository;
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

class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private CustomerRepository customerRepository;

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private OrderServiceImpl orderService;

    private Customer customer;

    private Category category;

    private Product product;

    private Order order;

    private OrderItem orderItem;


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

        category = Category.builder()
                .categoryId(1L)
                .categoryName("Electronics")
                .build();

        product = Product.builder()
                .productId(1L)
                .productName("Iphone 16")
                .productDesc("Apple Iphone")
                .price(60000D)
                .quantity(10L)
                .category(category)
                .build();

        orderItem = OrderItem.builder()
                .product(product)
                .quantity(2)
                .build();

        order = Order.builder()
                .customer(customer)
                .shippingAddress("Bangalore")
                .orderItems(List.of(orderItem))
                .build();
    }

    @Test
    void saveOrderSuccessfully(){
        when(customerRepository.findById(1L))
                .thenReturn(Optional.of(customer));

        when(productRepository.findById(1L))
                .thenReturn(Optional.of(product));

        when(orderRepository.save(any(Order.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Order savedOrder = orderService.saveOrder(order);

        assertNotNull(savedOrder);

        assertEquals(OrderStatus.PENDING, savedOrder.getOrderStatus());

        assertNotNull(savedOrder.getOrderDate());

        assertEquals(120000, savedOrder.getTotalAmount());

        assertEquals(8L, product.getQuantity());

        assertEquals(1, savedOrder.getOrderItems().size());

        verify(orderRepository, times(1))
                .save(any(Order.class));

        verify(productRepository, times(1))
                .save(product);
    }

    @Test
    void shouldThrowException(){
        when(customerRepository.findById(1L))
                .thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, ()->{
            orderService.saveOrder(order);
        });

        assertEquals("Customer not found", exception.getMessage());

        verify(orderRepository, never())
                .save(any(Order.class));
    }

    @Test
    void shouldThrowExcpetionWhenProductNotFound(){
        when(customerRepository.findById(1L))
                .thenReturn(Optional.of(customer));

        when(productRepository.findById(1L))
                .thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, ()->{
            orderService.saveOrder(order);
        });

        verify(orderRepository,never())
                .save(any(Order.class));


    }

    @Test
    void shouldThrowExceptionWhenStockIsInsufficient(){

        product.setQuantity(1L);

        when(customerRepository.findById(1L))
                .thenReturn(Optional.of(customer));

        when(productRepository.findById(1L))
                .thenReturn(Optional.of(product));

        RuntimeException exception =
                assertThrows(RuntimeException.class, () -> {
                    orderService.saveOrder(order);
                });

        assertTrue(exception.getMessage()
                .contains("Insufficient stock"));

        verify(orderRepository, never())
                .save(any(Order.class));
    }

    @Test
    void shouldReduceProductStockAfterOrder(){

        when(customerRepository.findById(1L))
                .thenReturn(Optional.of(customer));

        when(productRepository.findById(1L))
                .thenReturn(Optional.of(product));

        when(orderRepository.save(any(Order.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        orderService.saveOrder(order);

        assertEquals(8L,
                product.getQuantity());
    }

    @Test
    void shouldCalculateTotalAmountCorrectly(){

        when(customerRepository.findById(1L))
                .thenReturn(Optional.of(customer));

        when(productRepository.findById(1L))
                .thenReturn(Optional.of(product));

        when(orderRepository.save(any(Order.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Order savedOrder =
                orderService.saveOrder(order);

        assertEquals(120000D,
                savedOrder.getTotalAmount());
    }
}