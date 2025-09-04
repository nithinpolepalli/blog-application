package com.nithin.blog_application.implementations;

import com.nithin.blog_application.Payloads.CategoryDto;
import com.nithin.blog_application.entities.Category;
import com.nithin.blog_application.exceptions.ResourceNotFoundException;
import com.nithin.blog_application.repositories.CategoryRepo;
import com.nithin.blog_application.services.CategoryService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoryImpl implements CategoryService {

    @Autowired
    CategoryRepo repo;

    @Autowired
    ModelMapper modelMapper;

    @Override
    public CategoryDto createCategory(CategoryDto categoryDto) {
       Category category = categoryDtoToCategory(categoryDto);
       Category savedCategory = repo.save(category);

        return categoryToCategoryDto(savedCategory);
    }

    @Override
    public CategoryDto getCategoryById(Integer categoryId) {
        Category category = repo.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Category", "Id", categoryId));
        return categoryToCategoryDto(category);
    }

    @Override
    public CategoryDto updateCategory(CategoryDto categoryDto, Integer categoryId) {
        Category category = repo.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Category", "Id", categoryId));

        category.setCategoryTitle(categoryDto.getCategoryTitle());
        category.setCategoryDescription(categoryDto.getCategoryDescription());
        Category updatedCategory = repo.save(category);

        return categoryToCategoryDto(updatedCategory);
    }

    @Override
    public void deleteCategory(Integer categoryId) {
        // Implementation for deleting a category by its ID
        Category category = repo.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Category", "Id", categoryId));
        repo.delete(category);
    }

    @Override
    public List<CategoryDto> getAllCategories() {
        // Implementation for retrieving all categories
        List<Category> categoryList = repo.findAll();
        return  categoryList.stream().map(this::categoryToCategoryDto).toList();
    }

    public CategoryDto categoryToCategoryDto(Category category) {
        CategoryDto categoryDto = modelMapper.map(category, CategoryDto.class);
        return categoryDto;
    }

    public Category categoryDtoToCategory(CategoryDto categoryDto) {
        Category category = modelMapper.map(categoryDto, Category.class);
        return category;
    }
}
