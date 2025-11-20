package com.Kafka.demoProject.user_service.service;

import com.Kafka.demoProject.event.UserCreatedEvent;
import com.Kafka.demoProject.user_service.dto.CreateUserRequestDto;
import com.Kafka.demoProject.user_service.entity.User;
import com.Kafka.demoProject.user_service.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final KafkaTemplate<Long, UserCreatedEvent> kafkaTemplate;

    @Value("${kafka.topic.user-created-topic}")
    private String USER_CREATED_TOPIC;

    public void createUser(CreateUserRequestDto createUserRequestDto) {
          User savedUser = userRepository.save(modelMapper.map(createUserRequestDto, User.class));
          UserCreatedEvent userCreatedEvent = modelMapper.map(savedUser, UserCreatedEvent.class);
          kafkaTemplate.send(USER_CREATED_TOPIC,userCreatedEvent.getId(), userCreatedEvent);
    }

}
