package com.encora.purab.order_service.service;

import com.encora.purab.base_domain.constant.ServiceUrls;
import com.encora.purab.base_domain.dto.OrderEvent;
import com.encora.purab.base_domain.entity.order.Order;
import com.encora.purab.base_domain.entity.order.OrderItem;
import com.encora.purab.base_domain.entity.product.ProductAvailabilityResponse;
import com.encora.purab.order_service.kafka.OrderKafkaService;
import com.encora.purab.order_service.repository.OrderRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class OrderService {
    private OrderRepository orderRepository;
    private OrderItemService orderItemService;
    private OrderKafkaService orderKafkaService;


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

//        redirectToPaymentGateway();

        double totalAmount = getTotalAmount(orderItems);

        Order currentOrder = orderRepository.save(new Order(null, totalAmount));
        Long orderId = currentOrder.getOrderId();

        orderItemService.insertManyOrderItems(orderId, orderItems);

        OrderEvent orderEvent = new OrderEvent(currentOrder, "PENDING", "Order is made at " + LocalDateTime.now());

        orderKafkaService.sendMessage(orderEvent);

        return ResponseEntity.ok(currentOrder);
    }

    private static double getTotalAmount(List<OrderItem> orderItems) {
        double totalAmount = 0;
        for(OrderItem item : orderItems){
            totalAmount += item.getFinalAmount();
        }
        return totalAmount;
    }
}
