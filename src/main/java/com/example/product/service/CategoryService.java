package com.example.product.service;

import com.example.product.dto.CategoryDto;
import com.example.product.entity.Category;
import com.example.product.exception.CategoryAlreadyExist;
import com.example.product.exception.CategoryNameValidationException;
import com.example.product.mapping.CategoryMapping;
import com.example.product.repository.CategoryRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class CategoryService {
    @Autowired
    private CategoryRepository categoryRepository;
    public CategoryDto createCategory(CategoryDto categoryDto) {
        String categoryName = categoryDto.getName().trim();
        System.out.println(categoryName);
        if(categoryName.length()<3 || categoryName.isBlank()) {
          throw new CategoryNameValidationException("Category Name should be greater than or equal to 3 characters ");
        }

        Optional<Category> category1 = categoryRepository.findByName(categoryName);
        System.out.println(category1.isPresent());
        if(category1.isPresent()) {
            throw new CategoryAlreadyExist(categoryDto.getName()+" Category already exist ");
        }
        categoryDto.setName(categoryName);
        Category category = CategoryMapping.categoryDtoToCategory(categoryDto);
        Category newCategory = categoryRepository.save(category);
        CategoryDto newCategoryDto;
        newCategoryDto = CategoryMapping.categoryToCategoryDto(newCategory);
        return newCategoryDto;
    }
    public Category findCategoryById(long id) {
        Category category = categoryRepository.findById(id).orElseThrow(()->new RuntimeException("Category not found this" +id));
        return category;
    }
    public List<CategoryDto> getAllCategories() {
        List<CategoryDto> categoryDtos = new ArrayList<>();
        List<Category> categories = categoryRepository.findAll();
        for(Category category:categories) {
            CategoryDto categoryDto = CategoryMapping.categoryToCategoryDto(category);
            categoryDtos.add(categoryDto);
        }
        return categoryDtos;
    }
    public CategoryDto getCategoryById(Long id) {
        if(id != null) {
            Category category = categoryRepository.getReferenceById(id);
            if(category != null) {
                CategoryDto categoryDto = CategoryMapping.categoryToCategoryDto(category);
                return categoryDto;
            }
        }
        return null;

    }
    public CategoryDto updateCategoryById(Long id,CategoryDto categoryDto) {
        if(id !=  null) {
            Category category = categoryRepository.getReferenceById(id);
            category.setName(categoryDto.getName());
            Category category1 = categoryRepository.save(category);
            CategoryDto categoryDto1 = CategoryMapping.categoryToCategoryDto(category1);
            return categoryDto1;

        }
        return null;
    }
    public String deleteById(Long id) {
        if(id != null) {
            categoryRepository.deleteById(id);
            return "Category deleted with the id : "+id;
        }
        return "Category not found this id : "+id;
    }
}
