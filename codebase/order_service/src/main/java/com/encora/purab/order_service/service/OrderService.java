package com.encora.purab.order_service.service;

import com.encora.purab.base_domain.dto.OrderEvent;
import com.encora.purab.base_domain.entity.order.Order;
import com.encora.purab.base_domain.entity.order.OrderItem;
import com.encora.purab.order_service.kafka.OrderKafkaService;
import com.encora.purab.order_service.repository.OrderRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderService {
    OrderRepository orderRepository;
    OrderItemService orderItemService;
    OrderKafkaService orderKafkaService;

    public OrderService(OrderRepository orderRepository, OrderItemService orderItemService, OrderKafkaService orderKafkaService){
        this.orderRepository = orderRepository;
        this.orderItemService = orderItemService;
        this.orderKafkaService = orderKafkaService;
    }

    public ResponseEntity<List<Order>> getAllOrders(){
        return ResponseEntity.ok(orderRepository.findAll());
    }

    public ResponseEntity<Order> getOrderById(Long id){
        Optional<Order> response = orderRepository.findById(id);
        if(response.isPresent()){
            return ResponseEntity.ok(orderRepository.findById(id).get());
        }else{
            return ResponseEntity.notFound().build();
        }
    }

    public ResponseEntity<Order> createOrder(List<OrderItem> orderItems) {

//        check product Quantity -- MAKE API Call






//        traverse and insert all the order with the orderId of the current order
        double totalAmount = 0;
        for(OrderItem item : orderItems){
            totalAmount += item.getFinalAmount();
        }
        Order currentOrder = orderRepository.save(new Order(null, totalAmount));
        Long orderId = currentOrder.getOrderId();
//        insert each order item
        for(OrderItem item : orderItems){
            orderItemService.insertOrderItem(orderId,item);
        }

        OrderEvent orderEvent = new OrderEvent(currentOrder, "PENDING", "Order is pending...");

//        Kafka service to send message to kafka to update the product's quantity
        orderKafkaService.sendMessage(orderEvent);
        return ResponseEntity.ok(currentOrder);
    }
}
