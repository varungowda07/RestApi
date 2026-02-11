package com.example.product.service;

import com.example.product.dto.CategoryDto;
import com.example.product.entity.Category;
import com.example.product.mapping.CategoryMapping;
import com.example.product.repository.CategoryRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CategoryService {
    @Autowired
    private CategoryRepository categoryRepository;
    public CategoryDto createCategory(CategoryDto categoryDto) {
        System.out.println("categoryService");
        Category category = CategoryMapping.categoryDtoToCategory(categoryDto);
        Category newCategory = categoryRepository.save(category);
        System.out.println(newCategory);
        CategoryDto newCategoryDto;
        newCategoryDto = CategoryMapping.categoryToCategoryDto(newCategory);
        return newCategoryDto;
    }
    public Category findCategoryById(long id) {
        Category category = categoryRepository.findById(id).orElseThrow(()->new RuntimeException("Category not found this" +id));
        return category;
    }
}
