package com.example.product.controller;

import com.example.product.dto.CategoryDto;
import com.example.product.exception.CategoryAlreadyExist;
import com.example.product.exception.CategoryNameValidationException;
import com.example.product.service.CategoryService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/category")
@AllArgsConstructor
public class CategoryController {
    private CategoryService categoryService;
    //create category
    @PostMapping
    private ResponseEntity<?> createCategory(@RequestBody CategoryDto categoryDto)  {
//        try{
            CategoryDto newCategoryDto = categoryService.createCategory(categoryDto);
            return ResponseEntity.status(HttpStatus.CREATED).body(newCategoryDto);
//
//        }
//        catch (CategoryAlreadyExist e) {
//            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
//
//        }
//        catch (CategoryNameValidationException e){
//            return ResponseEntity.status(HttpStatus.LENGTH_REQUIRED).body(e.getMessage());
//        }

    }
    @GetMapping
    public ResponseEntity<List<CategoryDto>> getAllCategories() {
        List<CategoryDto> categoryDtos= categoryService.getAllCategories();
        return new ResponseEntity<>(categoryDtos,HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public CategoryDto getCategoryById(@PathVariable Long id) {
        return categoryService.getCategoryById(id);
    }
    @PutMapping("/{id}")
    public CategoryDto uodateCategoryById(@PathVariable Long id,@RequestBody CategoryDto categoryDto) {
      return categoryService.updateCategoryById(id,categoryDto);
    }
    @DeleteMapping("/{id}")
    public String deleteCategory(@PathVariable Long id) {
        return categoryService.deleteById(id);
    }


    //update category
    //delete category
    //getAll categorys
    //get category by Id
}
