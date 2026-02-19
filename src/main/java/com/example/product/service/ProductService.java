package com.example.product.service;

import com.example.product.dto.CategoryDto;
import com.example.product.dto.ProductDto;
import com.example.product.entity.Category;
import com.example.product.entity.Product;
import com.example.product.mapping.ProductMapping;
import com.example.product.repository.CategoryRepository;
import com.example.product.repository.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class ProductService {

    private  ProductRepository productRepository;
    private CategoryService categoryService;
    public ProductDto createProduct(ProductDto productDto) {
        Category category = categoryService.findCategoryById(productDto.getCategoryId());

            if(category == null) {
                throw  new RuntimeException("Category not found thid id : "+productDto.getCategoryId());
            }


            Product product = ProductMapping.productDtoToProduct(productDto,category);
            Product newProduct = productRepository.save(product);
            System.out.println(product);
            ProductDto newProductDto = ProductMapping.productToProductDto(newProduct);
            return newProductDto;


    }
    public List<ProductDto> getAllProducts() {
        List<Product> products = productRepository.findAll();
        List<ProductDto> productDtos = new ArrayList<>();
        for(int i=0;i<products.size();i++) {
            ProductDto productDto = ProductMapping.productToProductDto(products.get(i));
            productDtos.add(productDto);
        }
        return productDtos;
    }
    public ProductDto getProductById(Long id) {
        Product product = productRepository.getReferenceById(id);
        if(product != null) {
            return ProductMapping.productToProductDto(product);
        }
        return null;
    }
    public ProductDto updateProductById(Long id, ProductDto productDto) {
        if(id != null) {
            Product product = productRepository.getReferenceById(id);
                product.setName(productDto.getName());
                product.setPrice(productDto.getPrice());
                product.setDescription(productDto.getDescription());
                Category category = categoryService.findCategoryById(productDto.getCategoryId());
                product.setCategory(category);
                Product product1 = productRepository.save(product);
                ProductDto productDto1 = ProductMapping.productToProductDto(product1);
                return productDto1;

        }
        return null;
    }
    public String deleteById(Long id) {
        if(id != null) {
            productRepository.deleteById(id);
            return "Product deleted with the id : "+id;
        }
        return "Product not found with this id : "+id;
    }

}
