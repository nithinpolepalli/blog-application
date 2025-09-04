package com.nithin.blog_application.services;

import com.nithin.blog_application.Payloads.PostDto;
import com.nithin.blog_application.Payloads.PostResponse;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface PostService {

    public PostDto  createPost(PostDto postDto, Integer userId, Integer categoryId) ;


    public PostDto getPostById(Integer postId) ;

    public void deletePost(Integer postId) ;


    public PostDto updatePost(PostDto postDto, Integer postId);

    public PostResponse getAllPosts(Integer pageNumber, Integer pageSize , String sortBy, String sortDir);

    public List<PostDto> getPostsByCategory(Integer categoryId);

    public List<PostDto> getPostsByUser(Integer userId);

    public List<PostDto> searchPosts(String keyword);



}
