package com.agro.app.price.configuration;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicConfig {

    public static final String PRICE_QUOTE_EVENTS = "price-quote-events";

    @Bean
    NewTopic priceQuoteEventsTopic(){
        return TopicBuilder.name(PRICE_QUOTE_EVENTS)
                .partitions(3)
                .replicas(1)
                .build();
    }
}
