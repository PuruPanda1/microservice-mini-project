package com.encora.purab.order_service.service;

import com.encora.purab.base_domain.constant.ServiceUrls;
import com.encora.purab.base_domain.entity.order.OrderItem;
import com.encora.purab.base_domain.entity.product.ProductAvailabilityResponse;
import com.encora.purab.order_service.exception.OutOfStockException;
import com.encora.purab.order_service.repository.OrderItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class OrderItemService {
    private OrderItemRepository orderItemRepository;
    private RestTemplate restTemplate;

    public OrderItemService(OrderItemRepository orderItemRepository, RestTemplate restTemplate){
        this.orderItemRepository = orderItemRepository;
        this.restTemplate = restTemplate;
    }

    public void insertOrderItem(Long orderId, OrderItem orderItem){
        isOutOfStock(orderItem);

        orderItem.setOrderId(orderId);
        orderItemRepository.save(orderItem);
    }

    private void isOutOfStock(OrderItem orderItem) {
        ProductAvailabilityResponse productAvailabilityResponse = restTemplate.getForObject(ServiceUrls.PRODUCT_SERVICE+"/{id}/availability?quantity={qty}", ProductAvailabilityResponse.class, orderItem.getProductId(), orderItem.getProductQuantity());

        if(!productAvailabilityResponse.isAvailable()){
            throw new OutOfStockException("Out of Stock, Current stock = " + productAvailabilityResponse.getQuantity());
        }
    }

    public boolean insertManyOrderItems(Long orderId, List<OrderItem> orderItems){
        for(OrderItem item : orderItems){
            insertOrderItem(orderId,item);
        }
        return true;
    }
}
