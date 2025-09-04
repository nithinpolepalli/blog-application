package com.nithin.blog_application.implementations;

import com.nithin.blog_application.Payloads.PostDto;
import com.nithin.blog_application.Payloads.PostResponse;
import com.nithin.blog_application.entities.Category;
import com.nithin.blog_application.entities.Post;
import com.nithin.blog_application.entities.User;
import com.nithin.blog_application.exceptions.ResourceNotFoundException;
import com.nithin.blog_application.repositories.CategoryRepo;
import com.nithin.blog_application.repositories.PostsRepo;
import com.nithin.blog_application.repositories.UserRepo;
import com.nithin.blog_application.services.PostService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

@Service
public class PostImpl implements PostService {

    @Autowired
    PostsRepo postsRepo;

    @Autowired
    CategoryRepo categoryRepo;

    @Autowired
    UserRepo userRepo;

    @Autowired
    ModelMapper modelMapper;

    // Implement methods from PostService interface here

    @Override
    public PostDto createPost(PostDto postDto, Integer userId, Integer categoryId){
        Post post = postDtoToPost(postDto);

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "Id", userId));

        Category category = categoryRepo.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Category", "Id", categoryId));

        post.setUser(user);
        post.setCategory(category);

        Post savedPost = postsRepo.save(post);

        return postToPostDto(savedPost);

    }

    public PostDto getPostById(Integer postId){
        Post post = postsRepo.findById(postId)
                .orElseThrow(() -> new ResourceNotFoundException("Post", "Id", postId));
        return postToPostDto(post);
    }

    public void deletePost(Integer postId){
        Post post = postsRepo.findById(postId)
                .orElseThrow(() -> new ResourceNotFoundException("Post", "Id", postId));
        postsRepo.delete(post);
    }

    public PostDto updatePost(PostDto postDto, Integer postId){
        Post post = postsRepo.findById(postId)
                .orElseThrow(() -> new ResourceNotFoundException("Post", "Id", postId));

        post.setTitle(postDto.getTitle());
        post.setContent(postDto.getContent());
        post.setImageName(postDto.getImageName());

        Post updatedPost = postsRepo.save(post);

        return postToPostDto(updatedPost);
    }

    public PostResponse getAllPosts(Integer pageNumber, Integer pageSize , String sortBy, String sortDir) {
        // Implementation for retrieving all posts with pagination and sorting

        // pagaination == no of posts per page
        // pageNumber == current page number
        // pageSize == size of each page
    Sort sort;
        if(sortDir.equalsIgnoreCase("desc")){
            sort = Sort.by(sortBy).descending();
        } else {
            sort = Sort.by(sortBy).ascending();
        }
        Pageable pageable = PageRequest.of(pageNumber, pageSize , sort );
        Page<Post> pagePosts = postsRepo.findAll(pageable);
       List<Post> posts = pagePosts.getContent();
       // List<Post> postList = postsRepo.findAll();
        PostResponse postResponse = new PostResponse();
        postResponse.setContent(posts.stream().map(this::postToPostDto).toList());
        postResponse.setPageNumber(pagePosts.getNumber());
        postResponse.setPageSize(pagePosts.getSize());
        postResponse.setTotalElements(pagePosts.getTotalElements());
        postResponse.setTotalPages(pagePosts.getTotalPages());
        postResponse.setLastPage(pagePosts.isLast());
        return postResponse;
    }

    public List<PostDto> getPostsByCategory(Integer categoryId) {
//        Category category = categoryRepo.findById(categoryId)
//                .orElseThrow(() -> new ResourceNotFoundException("Category", "Id", categoryId));
        List<Post> posts = postsRepo.findByCategoryCategoryId(categoryId);
        return posts.stream().map(this::postToPostDto).toList();
    }

    public List<PostDto> getPostsByUser(Integer userId) {
//        User user = userRepo.findById(userId)
//                .orElseThrow(() -> new ResourceNotFoundException("User", "Id", userId));
        List<Post> posts = postsRepo.findByUserId(userId);
        return posts.stream().map(this::postToPostDto).toList();
    }

    public List<PostDto> searchPosts(String keyword) {
        List<Post> posts = postsRepo.findByTitleContaining(keyword);
        return posts.stream().map(this::postToPostDto).toList();
    }


    private PostDto postToPostDto(Post post) {

        return modelMapper.map(post, PostDto.class);
    }

    private Post postDtoToPost(PostDto postDto) {

        return modelMapper.map(postDto, Post.class);
    }



}
