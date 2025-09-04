package com.nithin.blog_application.exceptions;


import com.nithin.blog_application.Payloads.ApiResponse1;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse1> handleResourceNotFoundException(ResourceNotFoundException ex) {
        String message1 = ex.getMessage();
        ApiResponse1 apiResponse = new ApiResponse1(message1, false);
        return new ResponseEntity<>(apiResponse, HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,String>> methodArgumentNotValid(MethodArgumentNotValidException e){
        Map<String,String> error = new HashMap<>();
        e.getBindingResult().getFieldErrors().forEach(err -> {
                    error.put(err.getField(), err.getDefaultMessage());
                }
        );
        return new ResponseEntity<>(error , HttpStatus.BAD_REQUEST);

    }
}
