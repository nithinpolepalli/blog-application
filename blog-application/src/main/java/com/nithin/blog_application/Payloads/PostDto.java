package com.nithin.blog_application.Payloads;

import com.nithin.blog_application.entities.Category;
import com.nithin.blog_application.entities.Comment;
import com.nithin.blog_application.entities.User;

import java.util.ArrayList;
import java.util.List;

public class PostDto {

    private int postId;
    private String title;
    private String content;
    private CategoryDto category;
    private UserDto user;
    private String imageName;
    private List<CommentDto> comments = new ArrayList<>();

    public List<CommentDto> getComments() {
        return comments;
    }

    public void setComments(List<CommentDto> comments) {
        this.comments = comments;
    }

    public int getPostId() {
        return postId;
    }

    public void setPostId(int postId) {
        this.postId = postId;
    }

    public CategoryDto getCategory() {
        return category;
    }

    public String getImageName() {
        return imageName;
    }

    public void setImageName(String imageName) {
        this.imageName = imageName;
    }

    public void setCategory(CategoryDto category) {
        this.category = category;
    }

    public UserDto getUser() {
        return user;
    }

    public void setUser(UserDto user) {
        this.user = user;
    }



    // Getters and Setters


    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
