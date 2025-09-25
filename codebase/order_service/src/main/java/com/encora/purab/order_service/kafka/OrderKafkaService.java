package com.encora.purab.order_service.kafka;

import com.encora.purab.base_domain.constant.KafkaTopics;
import com.encora.purab.base_domain.dto.OrderEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;

@Service
public class OrderKafkaService {
    private final KafkaTemplate<String, OrderEvent> kafkaTemplate;

    public OrderKafkaService(KafkaTemplate<String, OrderEvent> kafkaTemplate){
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendMessage(OrderEvent orderEvent){
        System.out.println("Order Event is here -- > with order ID: " + orderEvent.getOrder().getOrderId());
        Message<OrderEvent> orderEventMessage = MessageBuilder
                .withPayload(orderEvent)
                .setHeader(KafkaHeaders.TOPIC, KafkaTopics.ORDER_EVENT)
                .build();

        kafkaTemplate.send(orderEventMessage);
    }



}
