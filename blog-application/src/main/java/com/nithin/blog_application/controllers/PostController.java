package com.nithin.blog_application.controllers;


import com.nithin.blog_application.Payloads.ApiResponse1;
import com.nithin.blog_application.Payloads.PostDto;
import com.nithin.blog_application.Payloads.PostResponse;
import com.nithin.blog_application.config.AppConstants;
import com.nithin.blog_application.services.FileService;
import com.nithin.blog_application.services.PostService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StreamUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.List;

@RestController
@RequestMapping("/api")
@Tag(name = "post API", description = "Operations related to posts")
public class PostController {

    @Autowired
    FileService fileService;

    @Autowired
    PostService postService;
    // Define endpoints for post operations here

    @Value("${images.folder}")
    String path;


    @PostMapping("/users/{userId}/categories/{categoryId}/posts")
    private ResponseEntity<PostDto> createPost(@RequestBody PostDto postDto, @PathVariable Integer userId, @PathVariable Integer categoryId) {
        PostDto createdPost = postService.createPost(postDto, userId, categoryId);
        return ResponseEntity.status(201).body(createdPost);
    }

    @GetMapping("/posts")
    private ResponseEntity<PostResponse> getAllPosts(@RequestParam(value = AppConstants.PAGE_NUMBER, defaultValue = "0", required = false) Integer pageNumber,
                                                     @RequestParam(value = AppConstants.PAGE_SIZE, defaultValue = "5", required = false) Integer pageSize,
                                                     @RequestParam(value = AppConstants.SORT_BY, defaultValue = "postId", required = false) String sortBy,
                                                     @RequestParam(value = AppConstants.SORT_DIR, defaultValue = "asc", required = false) String sortDir) {
        PostResponse posts = postService.getAllPosts(pageNumber, pageSize, sortBy, sortDir);
        return new ResponseEntity<>(posts, HttpStatus.OK);
    }

    @GetMapping("/posts/{postId}")
    private ResponseEntity<PostDto> getPostById(@PathVariable Integer postId) {
        PostDto post = postService.getPostById(postId);
        return new ResponseEntity<>(post, HttpStatus.OK);
    }

    @PutMapping("/posts/{postId}")
    private ResponseEntity<PostDto> updatePost(@RequestBody PostDto postDto, @PathVariable Integer postId) {
        PostDto updatedPost = postService.updatePost(postDto, postId);
        return new ResponseEntity<>(updatedPost, HttpStatus.OK);
    }

    @DeleteMapping("/posts/{postId}")
    private ResponseEntity<ApiResponse1> deletePost(@PathVariable Integer postId) {
        postService.deletePost(postId);
        return new ResponseEntity<>(new ApiResponse1("Post deleted successfully......", true), HttpStatus.OK);
    }

    @GetMapping("/category/{categoryId}/posts")
    private ResponseEntity<List<PostDto>> getPostsByCategory(@PathVariable Integer categoryId) {
        List<PostDto> posts = postService.getPostsByCategory(categoryId);
        return new ResponseEntity<>(posts, HttpStatus.OK);
    }

    @GetMapping("/user/{userId}/posts")
    private ResponseEntity<List<PostDto>> getPostsByUser(@PathVariable Integer userId) {
        List<PostDto> posts = postService.getPostsByUser(userId);
        return new ResponseEntity<>(posts, HttpStatus.OK);
    }

    @GetMapping("posts/search/{keyword}")
    private ResponseEntity<List<PostDto>> searchPosts(@PathVariable String keyword) {
        List<PostDto> posts = postService.searchPosts(keyword);
        return new ResponseEntity<>(posts, HttpStatus.OK);
    }


    @PostMapping("/posts/image/upload/{postId}")
    private ResponseEntity<PostDto> uploadPostImage(@RequestParam("image") MultipartFile image, @PathVariable Integer postId) {
        PostDto postDto = postService.getPostById(postId);
        try {
            String fileName = fileService.uploadImage(path, image);
            postDto.setImageName(fileName);
            PostDto updatedPost = postService.updatePost(postDto, postId);
            return new ResponseEntity<>(updatedPost, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }


    @GetMapping(path = "/posts/image/{imageName}", produces = {"image/jpeg", "image/png"})
    private void downloadImage(@PathVariable String imageName, HttpServletResponse response) {
        try {
            InputStream resource = fileService.getResource(path, imageName);
            response.setContentType(MediaType.IMAGE_JPEG_VALUE);
            StreamUtils.copy(resource, response.getOutputStream());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
