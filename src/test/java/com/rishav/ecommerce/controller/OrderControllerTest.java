package com.rishav.ecommerce.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rishav.ecommerce.model.*;
import com.rishav.ecommerce.service.OrderService;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;

import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;

import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.Mockito.when;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(OrderController.class)
class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private OrderService orderService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void saveOrder() throws Exception {

        Customer customer = Customer.builder()
                .userId(1L)
                .name("Rishav")
                .email("abc@gmail.com")
                .address("Bangalore")
                .contactNo("9999999999")
                .build();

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

        OrderItem orderItem = OrderItem.builder()
                .product(product)
                .quantity(2)
                .build();

        Order order = Order.builder()
                .orderId(1L)
                .customer(customer)
                .shippingAddress("Bangalore")
                .orderDate(LocalDateTime.now())
                .orderStatus(OrderStatus.PENDING)
                .totalAmount(120000D)
                .orderItems(List.of(orderItem))
                .build();

        when(orderService.saveOrder(order))
                .thenReturn(order);

        mockMvc.perform(post("/api/v1/order")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(order)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalAmount")
                        .value(120000D));
    }

    @Test
    void getOrders() throws Exception {

        Order order = Order.builder()
                .orderId(1L)
                .totalAmount(120000D)
                .build();

        when(orderService.getOrders())
                .thenReturn(List.of(order));

        mockMvc.perform(get("/api/v1/orders"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].totalAmount")
                        .value(120000D));
    }

    @Test
    void getOrderById() throws Exception {

        Order order = Order.builder()
                .orderId(1L)
                .totalAmount(120000D)
                .build();

        when(orderService.getOrderById(1L))
                .thenReturn(order);

        mockMvc.perform(get("/api/v1/order/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalAmount")
                        .value(120000D));
    }

    @Test
    void deleteOrder() throws Exception {

        mockMvc.perform(delete("/api/v1/order/1"))
                .andExpect(status().isOk());
    }
}