package com.encora.purab.base_domain.configuration;

import com.encora.purab.base_domain.constant.KafkaTopics;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
@EnableKafka
public class KafkaConfiguration{
    @Bean
    public NewTopic provideOrderEvent() {
        return TopicBuilder.name(KafkaTopics.ORDER_EVENT).build();
    }

    @Bean
    public NewTopic provideProductEvent() {
        return TopicBuilder.name(KafkaTopics.PRODUCT_EVENT).build();
    }
}
