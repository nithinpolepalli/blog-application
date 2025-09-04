package com.nithin.blog_application.repositories;

import com.nithin.blog_application.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepo extends JpaRepository<Category, Integer> {

    // Custom query methods can be defined here if needed
    // For example, to find a category by its title:
    // Optional<Category> findByCategoryTitle(String categoryTitle);
}
