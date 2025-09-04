package com.nithin.blog_application.controllers;


import com.nithin.blog_application.Payloads.ApiResponse1;
import com.nithin.blog_application.Payloads.CommentDto;
import com.nithin.blog_application.services.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class CommentContoller {

    @Autowired
    private CommentService commentService;

    @PostMapping("/user/{userId}/post/{postId}/comments")
    private ResponseEntity<CommentDto> createComment(@RequestBody CommentDto commentDto, @PathVariable Integer userId, @PathVariable Integer postId) {
        CommentDto createdComment = commentService.createComment(postId, userId, commentDto);
        return ResponseEntity.status(201).body(createdComment);

    }

    @DeleteMapping("/comments/{commentId}")
    private ResponseEntity<ApiResponse1> deleteComment(@PathVariable Integer commentId) {

        commentService.deleteComment(commentId);

        return new ResponseEntity<>(new ApiResponse1("deleted successfully" , true) , HttpStatus.OK);


    }
}

