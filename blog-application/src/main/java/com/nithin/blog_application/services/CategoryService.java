package com.nithin.blog_application.services;

import com.nithin.blog_application.Payloads.CategoryDto;

import java.util.List;

public interface CategoryService {

    CategoryDto createCategory(CategoryDto categoryDto);

    CategoryDto updateCategory(CategoryDto categoryDto, Integer categoryId);

    CategoryDto getCategoryById(Integer categoryId);

    void deleteCategory(Integer categoryId);

    List<CategoryDto> getAllCategories();
}
