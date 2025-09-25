package com.encora.purab.product_service.configuration;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
@EnableKafka
public class KafkaConfig {
    @Bean
    public NewTopic availabilityRequests() {
        return TopicBuilder.name("product-availability-requests").build();
    }

    @Bean
    public NewTopic availabilityResponses() {
        return TopicBuilder.name("product-availability-responses").build();
    }

    @Bean
    public NewTopic orderPlaced() {
        return TopicBuilder.name("order-placed").build();
    }

    @Bean
    public NewTopic productUpdated() {
        return TopicBuilder.name("product-updated").build();
    }
}
