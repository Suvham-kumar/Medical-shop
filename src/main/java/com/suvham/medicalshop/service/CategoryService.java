package com.suvham.medicalshop.service;

import com.suvham.medicalshop.dto.CategoryRequest;
import com.suvham.medicalshop.dto.CategoryResponse;
import com.suvham.medicalshop.entity.Category;
import com.suvham.medicalshop.exception.ResourceNotFoundException;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.suvham.medicalshop.repository.CategoryRepository;
@Service
public class CategoryService {
    private final CategoryRepository categoryRepository;
    
    public CategoryService(CategoryRepository categoryRepository){
        this.categoryRepository = categoryRepository;
    }

    public CategoryResponse saveCategory(CategoryRequest categoryRequest){
        Category category = new Category();
        category.setCategoryName(categoryRequest.getCategoryName());
        category.setDescription(categoryRequest.getDescription());
        
        Category savedCategory = categoryRepository.save(category);
        return convertToResponse(savedCategory);
    }

    public List<CategoryResponse> getAllCategories(){
        return categoryRepository.findAll().stream().map(this::convertToResponse).toList();
    }
    public Optional<CategoryResponse> getCategoryById(Integer id){
        return categoryRepository.findById(id).map(this::convertToResponse);
    }
    public CategoryResponse updateCategory(Integer id, CategoryRequest categoryRequest){
        Category existingCategory = categoryRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Category not found"));

        existingCategory.setCategoryName(categoryRequest.getCategoryName());
        existingCategory.setDescription(categoryRequest.getDescription());

        Category savedCategory = categoryRepository.save(existingCategory);
        return convertToResponse(savedCategory);
    }
    public String deleteCategory(Integer id){
        categoryRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Category not found"));
        categoryRepository.deleteById(id);
        return "Category deleted successfully";
    }
    private CategoryResponse convertToResponse(Category category){
        CategoryResponse categoryResponse = new CategoryResponse();
        categoryResponse.setId(category.getId());
        categoryResponse.setCategoryName(category.getCategoryName());
        categoryResponse.setDescription(category.getDescription());
        return categoryResponse;
    }
}
