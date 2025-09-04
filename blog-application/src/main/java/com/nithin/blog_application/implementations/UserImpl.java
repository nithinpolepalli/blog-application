package com.nithin.blog_application.implementations;

import com.nithin.blog_application.Payloads.UserDto;
import com.nithin.blog_application.entities.User;
import com.nithin.blog_application.exceptions.ResourceNotFoundException;
import com.nithin.blog_application.repositories.UserRepo;
import com.nithin.blog_application.services.UserService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class UserImpl implements UserService {

    // This class will implement the UserService interface
    // and provide the logic for user-related operations.

    // Example method to create a user
    // public UserDto createUser(UserDto userDto) {
    //     // Logic to save userDto to the database
    //     return savedUserDto;
    // }

    // Other methods like updateUser, getUserById, deleteUser, etc. will be implemented here.
    @Autowired
    UserRepo repo;

    @Autowired
    ModelMapper modelMapper;

    @Autowired
    private JWTService jwtService;

    @Autowired
    private AuthenticationManager authManager;

    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);


    public UserDto createUser(UserDto userDto) {
        User user = UserDtoToUser(userDto);
        user.setPassword(encoder.encode(user.getPassword()));
        User savedUser = repo.save(user);

        return UserToUserDto(savedUser);
    }

    public String verify(User user) {
        Authentication authentication = authManager.authenticate(new UsernamePasswordAuthenticationToken(user.getName(), user.getPassword()));
        if (authentication.isAuthenticated()) {
            return jwtService.generateToken(user.getName());
        } else {
            return "fail";
        }
    }

    public UserDto updateUser(UserDto userDto, int userId) {
        User user = repo.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User" , "Id" , userId));

        user.setName(userDto.getName());
        user.setEmail(userDto.getEmail());
        user.setPassword(userDto.getPassword());
        user.setAbout(userDto.getAbout());
        User updatedUser = repo.save(user);

        return UserToUserDto(updatedUser);
    }

    public UserDto getUserById(int userId) {
        User user = repo.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User" , "Id" , userId));
        return UserToUserDto(user);
    }

    public List<UserDto> getAllUsers() {
        List<User> users = repo.findAll();
        return users.stream().map(this::UserToUserDto).toList();
    }

    public void deleteUser(int userId) {
        User user = repo.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User" , "Id" , userId));
        repo.delete(user);
    }

    public UserDto UserToUserDto(User user){
        // Convert User entity to UserDto using ModelMapper
        // This is a utility method to convert between entity and DTO
        // It uses ModelMapper to map fields from User to UserDto

       UserDto userDto = modelMapper.map(user , UserDto.class);
        return userDto;

    }

    public User UserDtoToUser(UserDto userDto) {
        User user = modelMapper.map(userDto , User.class);
        return user;
    }
}
