package com.finora.user.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.finora.user.dto.CreateUserRequest;
import com.finora.user.entity.User;
import com.finora.user.service.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor

public class UserController {
    private final UserService userService;


    @PostMapping
    public User createUser(@Request @Valid CreateUserRequest request){
        return userService.createUser(request);
    }
}
