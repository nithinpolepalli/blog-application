package com.nithin.blog_application.services;

import com.nithin.blog_application.Payloads.UserDto;

import java.util.List;

public interface UserService {

    UserDto createUser(UserDto userDto);
    UserDto updateUser(UserDto userDto, int userId);
    UserDto getUserById(int userId);
    void deleteUser(int userId);
    List<UserDto> getAllUsers();
}
