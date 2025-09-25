package com.encora.purab.product_service.kafka;

import com.encora.purab.base_domain.constant.KafkaTopics;
import com.encora.purab.base_domain.dto.OrderEvent;
import com.encora.purab.base_domain.entity.product.Product;
import com.encora.purab.product_service.service.ProductService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import static com.encora.purab.base_domain.constant.KafkaTopics.ORDER_EVENT;

@Service
public class ProductKafkaService {

    private final KafkaTemplate<String, String> kafkaTemplate;

    public ProductKafkaService(KafkaTemplate<String, String> kafkaTemplate, ProductService productService) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @KafkaListener(
            topics = KafkaTopics.ORDER_EVENT,
            groupId = "product-service-group",
            containerFactory = "orderEventKafkaListenerContainerFactory"
    )
    public void consumeOrderEvent(OrderEvent orderEvent){

    }

}
