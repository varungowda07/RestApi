package com.example.product.controller;

import com.example.product.dto.CategoryDto;
import com.example.product.entity.Category;
import com.example.product.service.CategoryService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/category")
@AllArgsConstructor
public class CategoryController {
    private CategoryService categoryService;
    //create category
    @PostMapping
    private CategoryDto createCategory(@RequestBody CategoryDto categoryDto)  {
        System.out.println("categoryControll");
        CategoryDto newCategoryDto = categoryService.createCategory(categoryDto);
        return newCategoryDto;

    }
    //update category
    //delete category
    //getAll categorys
    //get category by Id
}
