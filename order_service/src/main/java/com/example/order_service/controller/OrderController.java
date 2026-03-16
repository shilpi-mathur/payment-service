package com.example.order_service.controller;

import com.example.order_service.entity.OrderEntity;
import com.example.order_service.service.OrderService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;


    @RestController
    @RequestMapping("/orders")
    public class OrderController {

        private final OrderService orderService;
        private static final Logger log = LoggerFactory.getLogger(OrderController.class);   
        public OrderController(OrderService orderService) {
            this.orderService = orderService;
        }
       
        @GetMapping("/all")
        public List<OrderEntity> getAllOrders() { 
            log.info("Fetching all orders");
            return orderService.getAllOrders();
        }

        @PostMapping("/add")
        public ResponseEntity<OrderEntity> createOrder(@RequestBody OrderEntity order) {
            log.info("Received request to create order: {}", order);
            OrderEntity createdOrder = orderService.createOrder(order);
            log.info("Order created with ID: {}", createdOrder.getOrderId());
            return ResponseEntity.ok(createdOrder); 
        }

        @GetMapping("/{id}")
        public OrderEntity getOrder(@PathVariable Long id) {
            return orderService.getOrderById(id);
        }

        @DeleteMapping("/{id}")
        public ResponseEntity<Void> deleteOrder(@PathVariable Long id) {
            orderService.deleteOrder(id);
            return ResponseEntity.noContent().build();
        }
      

    }    