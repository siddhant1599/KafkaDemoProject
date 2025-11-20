package com.Kafka.demoProject.user_service.controller;

import com.Kafka.demoProject.user_service.dto.CreateUserRequestDto;
import com.Kafka.demoProject.user_service.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.*;

@RestController
@Slf4j
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final UserService userService;
    @Value("${kafka.topic.user-random-topic}")
    private String USER_RANDOM_TOPIC;

    @PostMapping("/{message}")
    public ResponseEntity<String> sendMessage(@PathVariable String message){
       for(int i = 0; i < 1000 ; i++){
           kafkaTemplate.send(USER_RANDOM_TOPIC, "" + i%2,message+ " " + i);
       }
        return ResponseEntity.ok("message queued");
    }

    @PostMapping
    public ResponseEntity<String> createUser(@RequestBody CreateUserRequestDto createUserRequestDto){
        userService.createUser(createUserRequestDto);
        return ResponseEntity.ok("user is created");
    }
}
