package com.encora.purab.order_service.controller;

import com.encora.purab.base_domain.entity.order.Order;
import com.encora.purab.base_domain.entity.order.OrderItem;
import com.encora.purab.order_service.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    OrderService orderService;
    public OrderController(OrderService orderService){
        this.orderService = orderService;
    }
    @GetMapping("")
    ResponseEntity<List<Order>> getAllOrders(){
        return orderService.getAllOrders();
    }
    
    @GetMapping("/{id}")
    ResponseEntity<Order> getOrderById(@PathVariable("id") Long id){
        return orderService.getOrderById(id);
    }

    @PostMapping("")
    ResponseEntity<Order> createOrder(@RequestBody List<OrderItem> orderItems){
        return orderService.createOrder(orderItems);
    }
}
