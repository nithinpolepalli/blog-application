package com.nithin.blog_application.repositories;

import com.nithin.blog_application.entities.Post;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PostsRepo extends JpaRepository<Post, Integer> {
    // Additional query methods can be defined here if needed
    // For example, you can add methods to find posts by title, category, etc.

    List<Post> findByUserId(Integer id);
    List<Post> findByCategoryCategoryId(Integer categoryId);
    List<Post> findByTitleContaining(String title);

}
