package com.nithin.blog_application.controllers;

import com.nithin.blog_application.Payloads.ApiResponse1;
import com.nithin.blog_application.Payloads.UserDto;
import com.nithin.blog_application.services.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@Tag(name = "User API", description = "Operations related to Users")
//Groups all endpoints inside UserController under User API in Swagger UI.
public class UserController {
    @Autowired
    private UserService userService;
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Success"),
            @ApiResponse(responseCode = "400", description = "Invalid ID supplied"),
            @ApiResponse(responseCode = "404", description = "User not found")
    })
// Multiple response codes:
    @PostMapping("/create")
    public ResponseEntity<UserDto> createUser(@Valid @RequestBody UserDto userDto) {
      UserDto userDto1 = userService.createUser(userDto);
      return new ResponseEntity<>(userDto1 , HttpStatusCode.valueOf(201));

    }

    @GetMapping("/{userId}")
    @Operation(
            summary = "Get user by ID",
            description = "Fetch a user from the system by its ID",
            responses = {
                    @ApiResponse(responseCode = "200", description = "User found"),
                    @ApiResponse(responseCode = "404", description = "User not found")
            }
    )
    //Adds title, description, and response codes for the endpoint.
    public ResponseEntity<UserDto> getUserById(@PathVariable int userId) {
        UserDto userDto = userService.getUserById(userId);
        return new ResponseEntity<>(userDto, HttpStatusCode.valueOf(200));
    }
    @DeleteMapping("/{userId}")
    public ResponseEntity<ApiResponse1> deleteUser(@PathVariable int userId) {
        userService.deleteUser(userId);
        return new ResponseEntity<>(new ApiResponse1("user deleted successfully", true), HttpStatus.OK);
    }

    @GetMapping("/all")
    public ResponseEntity<List<UserDto>> getAllUsers() {
       // System.out.println(userImpl.getClass().getName());
        List<UserDto> userDtos = userService.getAllUsers();
        return new ResponseEntity<>(userDtos, HttpStatus.OK);
    }
    @PutMapping("/{userId}")
    public ResponseEntity<UserDto> updateUser(@Valid @RequestBody UserDto userDto, @PathVariable int userId) {
        UserDto updatedUser = userService.updateUser(userDto, userId);
        return new ResponseEntity<>(updatedUser, HttpStatusCode.valueOf(200));
    }


}
