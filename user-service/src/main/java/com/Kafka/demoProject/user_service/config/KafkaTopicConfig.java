package com.Kafka.demoProject.user_service.config;

import lombok.RequiredArgsConstructor;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaTopicConfig {

    @Value("${kafka.topic.user-random-topic}")
    private String USER_RANDOM_TOPIC;
    @Value("${kafka.topic.user-created-topic}")
    private String USER_CREATED_TOPIC;

    @Bean
    public NewTopic userRandomTopic(){
        return new NewTopic(USER_RANDOM_TOPIC, 3, (short)1);
    }

    @Bean
    public NewTopic userCreatedTopic(){
        return new NewTopic(USER_CREATED_TOPIC, 3, (short)1);
    }
}
