package com.example.order_service.service;

import com.example.order_service.entity.OrderEntity;
import com.example.order_service.event.OrderCreatedEvent;
import com.example.order_service.repository.OrderRepository;
import com.example.order_service.kafka.OrderProducer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderProducer orderProducer;

    private static final Logger log = LoggerFactory.getLogger(OrderService.class);

    public OrderService(OrderRepository orderRepository, OrderProducer orderProducer) {
        this.orderRepository = orderRepository;
        this.orderProducer = orderProducer; 
    }
    
    public OrderEntity createOrder(OrderEntity order) {
        log.info("Creating order for product: {}", order.getProduct());
        OrderEntity savedOrder = orderRepository.save(order);
        OrderCreatedEvent event = new OrderCreatedEvent(savedOrder.getOrderId(), savedOrder.getTotalAmount());
        orderProducer.sendOrderEvent(event);
        return savedOrder;
    }

    @Cacheable(value = "orders", key = "#id")
    public OrderEntity getOrderById(Long id) {
        if(id == null) {
            throw new RuntimeException("Order ID cannot be null");
        }   
        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    @Cacheable(value = "orders")
    public List<OrderEntity> getAllOrders() {
        log.info("Get all orders from repository");
        return orderRepository.findAll();
    }

    @CacheEvict(value = "orders", key = "#id")
    public void deleteOrder(Long id) {
        if(id == null || !orderRepository.existsById(id)) {
            throw new RuntimeException("Order not found");
        }
        orderRepository.deleteById(id);
    }

    
}