package com.Naveen.Sportsmart.JavaSpringboot.service.interf;


import com.Naveen.Sportsmart.JavaSpringboot.dto.CategoryDto;
import com.Naveen.Sportsmart.JavaSpringboot.dto.Response;

public interface CategoryService {

    Response createCategory(CategoryDto categoryRequest);
    Response updateCategory(Long categoryId, CategoryDto categoryRequest);
    Response getAllCategories();
    Response getCategoryById(Long categoryId);
    Response deleteCategory(Long categoryId);
}
