package com.encora.purab.product_service.kafka;

import com.encora.purab.base_domain.entity.product.Product;
import com.encora.purab.product_service.service.ProductService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class ProductKafkaService {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ProductService productService;

    public ProductKafkaService(KafkaTemplate<String, String> kafkaTemplate, ProductService productService) {
        this.kafkaTemplate = kafkaTemplate;
        this.productService = productService;
    }

    //    receives the request for product availability and return current available quantity!
    @KafkaListener(topics = "product-availability-requests", groupId = "product-service")
    public void handleAvailabilityRequest(String message) throws JsonProcessingException {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode req = mapper.readTree(message);

        Long orderId = req.get("orderId").asLong();
        Long productId = req.get("productId").asLong();
        int quantity = req.get("quantity").asInt();

        int currentStock = productService.getProductById(productId).hasBody()?
                productService.getProductById(productId).getBody().getProductQuantity()
                :0;

        boolean isAvailable = currentStock >= quantity;

        ObjectNode response = mapper.createObjectNode();
        response.put("orderId", orderId);
        response.put("productId", productId);
        response.put("currentStock", currentStock);
        response.put("isAvailable", isAvailable);

        kafkaTemplate.send("product-availability-responses", response.toString());

    }

    @KafkaListener(topics = "order-placed", groupId = "product-service")
    public void handleOrderPlace(String message) throws JsonProcessingException {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode req = mapper.readTree(message);

        Long productId = req.get("productId").asLong();
        int quantity = req.get("quantity").asInt();
        Product product = productService.getProductById(productId).getBody();

        if(product!=null){
            product.setProductQuantity(Math.max(0,(product.getProductQuantity())-quantity));
            product = productService.updateProduct(product).getBody();
        }

        ObjectNode update = mapper.createObjectNode();
        update.put("productId", productId);
        update.put("newQuantity", product.getProductQuantity());

        kafkaTemplate.send("product-updated", update.toString());
    }
}
