package com.finora.user.service;

import org.springframework.stereotype.Service;

import com.finora.user.dto.CreateUserRequest;
import com.finora.user.entity.User;
import com.finora.user.repository.UserRepository;

import lombok.RequiredArgsConstructor;
@Service
@RequiredArgsConstructor

public class UserService {

    private final UserRepository userRepository;

    public User createUser(CreateUserRequest request){
        User user = User.builder()
                    .fullName(request.getFullName())
                    .email(request.getEmail())
                    .password(request.getPassword())
                    .build();

            return userRepository.save(user);
    }
}
