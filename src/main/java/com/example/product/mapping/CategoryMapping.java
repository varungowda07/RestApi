package com.example.product.mapping;

import com.example.product.dto.CategoryDto;
import com.example.product.dto.ProductDto;
import com.example.product.entity.Category;
import com.example.product.entity.Product;

import java.util.ArrayList;
import java.util.List;

public class CategoryMapping {
    public static CategoryDto categoryToCategoryDto(Category category) {
        System.out.println(category);
        if(category == null ) {
            return  null;
        }
        List<ProductDto> productList = new ArrayList<>();
        if(category.getProducts() != null) {
            for(int i=0;i<category.getProducts().size();i++) {
                ProductDto productDto = new ProductDto();
                productDto.setCategoryId(category.getId());
                productDto.setName(category.getProducts().get(i).getName());
                productDto.setPrice(category.getProducts().get(i).getPrice());
                productDto.setDescription(category.getProducts().get(i).getDescription());
                productDto.setId(category.getProducts().get(i).getId());
                productList.add(productDto);

            }
        }

        CategoryDto categoryDto = new CategoryDto();
        categoryDto.setId(category.getId());
        categoryDto.setName(category.getName());
        categoryDto.setProducts(productList);
        return categoryDto;
    }
    public static Category categoryDtoToCategory(CategoryDto categoryDto) {
        Category newCategory = new Category();
        newCategory.setName(categoryDto.getName());
        return newCategory;
    }
}
