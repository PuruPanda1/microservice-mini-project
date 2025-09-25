package com.encora.purab.product_service.kafka;

import com.encora.purab.base_domain.constant.KafkaTopics;
import com.encora.purab.base_domain.constant.ServiceUrls;
import com.encora.purab.base_domain.dto.OrderEvent;
import com.encora.purab.base_domain.entity.order.Order;
import com.encora.purab.base_domain.entity.order.OrderItem;
import com.encora.purab.base_domain.entity.product.Product;
import com.encora.purab.product_service.service.ProductService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

import static com.encora.purab.base_domain.constant.KafkaTopics.ORDER_EVENT;

@Service
public class ProductKafkaService {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final RestTemplate restTemplate;

    public ProductKafkaService(KafkaTemplate<String, String> kafkaTemplate, RestTemplate restTemplate) {
        this.kafkaTemplate = kafkaTemplate;
        this.restTemplate = restTemplate;
    }

    @KafkaListener(
            topics = KafkaTopics.ORDER_EVENT,
            groupId = "product-service-group",
            containerFactory = "orderEventKafkaListenerContainerFactory"
    )
    public void consumeOrderEvent(OrderEvent orderEvent){
        System.out.println(orderEvent.getOrder().getOrderId());
//        need all the orderItems for changing the quantity! Not just the order
//        ANOTHER IDEA -- modify all the products with ---order.orderItem.product.ID---
        Order order = orderEvent.getOrder();
        List<OrderItem> orderItems = getAllOrderItems(); // make API call to get all the orders
//        modify each order Items quantity
        for(OrderItem item : orderItems){
            var product = getProductById(item.getProductId());
            product.setProductQuantity(product.getProductQuantity()-item.getProductQuantity());
            updateProduct(product);
        }
    }

    private List<OrderItem> getAllOrderItems() {
        return List.of(restTemplate.getForObject(ServiceUrls.ORDER_SERVICE, OrderItem[].class));
    }

    private Product getProductById(Long productId){
        return restTemplate.getForObject(ServiceUrls.PRODUCT_SERVICE, Product.class);
    }

    private void updateProduct(Product product){
        restTemplate.postForObject(ServiceUrls.PRODUCT_SERVICE, product, Product.class);
    }

}
