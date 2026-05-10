package com.rishav.ecommerce.service;

import com.rishav.ecommerce.model.Order;
import jakarta.validation.Valid;

import java.util.List;

public interface OrderService {
    public Order saveOrder(@Valid Order order);

    public List<Order> getAllOrders();
}
