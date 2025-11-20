package com.Kafka.demoProject.notification_service.consumer;

import com.Kafka.demoProject.event.UserCreatedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class UserKafkaConsumer {

    @KafkaListener(topicPattern = "user-random-topic")
    public void handleUserRandomTopic1(String message){

        log.info("handleUserRandomTopic1 message received : {}", message);
    }

    @KafkaListener(topicPattern = "user-random-topic")
    public void handleUserRandomTopic2(String message){

        log.info("handleUserRandomTopic2 message received : {}", message);
    }

    @KafkaListener(topicPattern = "user-random-topic")
    public void handleUserRandomTopic3(String message){

        log.info("handleUserRandomTopic3 message received : {}", message);
    }


    @KafkaListener(topicPattern = "user-created-topic")
    public void handleUserCreatedTopic(UserCreatedEvent userCreatedEvent){

        log.info("handleUserCreatedTopic message received : {}", userCreatedEvent.getEmail());
    }
}
