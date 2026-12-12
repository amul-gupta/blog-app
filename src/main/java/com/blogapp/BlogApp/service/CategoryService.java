package com.blogapp.BlogApp.service;

import com.blogapp.BlogApp.dto.request.CategoryRequest;
import com.blogapp.BlogApp.dto.response.CategoryResponse;

import java.util.List;

public interface CategoryService {

    // 1. Create
    CategoryResponse createCategory(CategoryRequest request);

    // 2. Update
    CategoryResponse updateCategory(Long id, CategoryRequest request);

    // 3. Delete
    void deleteCategory(Long id);

    // 4. Get All
    List<CategoryResponse> getAllCategories();

    // 5. Get Single
    CategoryResponse getCategoryById(Long id);
}