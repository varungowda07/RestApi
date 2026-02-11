package com.example.product.service;

import com.example.product.dto.ProductDto;
import com.example.product.entity.Category;
import com.example.product.entity.Product;
import com.example.product.mapping.ProductMapping;
import com.example.product.repository.CategoryRepository;
import com.example.product.repository.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class ProductService {

    private  ProductRepository productRepository;
    private CategoryService categoryService;
    public ProductDto createProduct(ProductDto productDto) {
        if(productDto == null) {
            return null;
        }
        Category category = categoryService.findCategoryById(productDto.getCategoryId());
        Product product = ProductMapping.productDtoToProduct(productDto,category);
        Product newProduct = productRepository.save(product);
        System.out.println(product);
        ProductDto newProductDto = ProductMapping.productToProductDto(newProduct);
        return newProductDto;
    }

}
