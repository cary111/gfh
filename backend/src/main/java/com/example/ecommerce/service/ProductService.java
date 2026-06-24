package com.example.ecommerce.service;

import com.example.ecommerce.entity.Product;

import java.util.List;
import java.util.Map;

public interface ProductService {

    int addProduct(Product product);

    int updateProduct(Product product);

    int deleteProduct(Long id);

    Product getProductById(Long id);

    List<Product> getAllProducts();

    List<Product> getProductsByCategory(String category);

    Map<String, Object> getProductsByPage(Integer page, Integer size, String category);

}
