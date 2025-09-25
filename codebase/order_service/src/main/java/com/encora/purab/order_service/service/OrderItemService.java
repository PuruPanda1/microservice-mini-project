package com.encora.purab.order_service.service;

import com.encora.purab.base_domain.entity.order.OrderItem;
import com.encora.purab.order_service.repository.OrderItemRepository;
import org.springframework.stereotype.Service;

@Service
public class OrderItemService {
    OrderItemRepository orderItemRepository;
    public OrderItemService(OrderItemRepository orderItemRepository){
        this.orderItemRepository = orderItemRepository;
    }

    public OrderItem insertOrderItem(Long orderId, OrderItem orderItem){
        orderItem.setOrderId(orderId);
        orderItemRepository.save(orderItem);
        return orderItem;
    }
}
