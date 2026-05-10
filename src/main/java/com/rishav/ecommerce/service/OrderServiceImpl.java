package com.rishav.ecommerce.service;

import com.rishav.ecommerce.model.*;
import com.rishav.ecommerce.repository.CustomerRepository;
import com.rishav.ecommerce.repository.OrderRepository;
import com.rishav.ecommerce.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;

    public OrderServiceImpl(OrderRepository orderRepository, CustomerRepository customerRepository, ProductRepository productRepository){
        this.orderRepository = orderRepository;
        this.customerRepository = customerRepository;
        this.productRepository = productRepository;
    }


    @Override
    @Transactional
    public Order saveOrder(Order order) {

        Customer customer = customerRepository
                .findById(order.getCustomer().getUserId())
                .orElseThrow(() ->
                        new RuntimeException("Customer not found"));

        Order newOrder = new Order();

        newOrder.setCustomer(customer);

        newOrder.setOrderDate(LocalDateTime.now());

        newOrder.setOrderStatus(OrderStatus.PENDING);

        newOrder.setShippingAddress(order.getShippingAddress());

        double totalAmount = 0;

        List<OrderItem> finalOrderItems = new ArrayList<>();

        for(OrderItem item : order.getOrderItems()) {

            Product product = productRepository
                    .findById(item.getProduct().getProductId())
                    .orElseThrow(() ->
                            new RuntimeException("Product not found"));

            if(product.getQuantity() < item.getQuantity()) {
                throw new RuntimeException(
                        "Insufficient stock for product: "
                                + product.getProductName()
                );
            }

            double subtotal = product.getPrice() * item.getQuantity();

            OrderItem orderItem = new OrderItem();

            orderItem.setProduct(product);

            orderItem.setQuantity(item.getQuantity());

            orderItem.setPrice(product.getPrice());

            orderItem.setOrder(newOrder);

            finalOrderItems.add(orderItem);

            totalAmount += subtotal;

            product.setQuantity(
                    product.getQuantity() - item.getQuantity()
            );

            productRepository.save(product);
        }

        newOrder.setOrderItems(finalOrderItems);

        newOrder.setTotalAmount(totalAmount);

        return orderRepository.save(newOrder);
    }

    @Override
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }


}
