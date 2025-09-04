package com.nithin.blog_application.controllers;

import com.nithin.blog_application.Payloads.UserDto;
import com.nithin.blog_application.entities.User;
import com.nithin.blog_application.implementations.UserImpl;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RegisterAndLoginController {

    @Autowired
    private UserImpl service;

    @Autowired
    private ModelMapper modelMapper;

    @PostMapping("/register")
    public UserDto registerUser(@RequestBody User user) {
        UserDto dto = service.createUser(modelMapper.map(user, UserDto.class));
        return dto;

    }

    @PostMapping("/login")
    public String login(@RequestBody User user) {

        return service.verify(user);
    }
}