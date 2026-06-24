package com.example.ecommerce.service.impl;

import com.example.ecommerce.entity.Product;
import com.example.ecommerce.mapper.ProductMapper;
import com.example.ecommerce.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductMapper productMapper;

    @Override
    public int addProduct(Product product) {
        long now = System.currentTimeMillis();
        product.setCreatedAt(now);
        product.setUpdatedAt(now);
        product.setStatus(1);
        return productMapper.insert(product);
    }

    @Override
    public int updateProduct(Product product) {
        product.setUpdatedAt(System.currentTimeMillis());
        return productMapper.update(product);
    }

    @Override
    public int deleteProduct(Long id) {
        Product product = productMapper.selectById(id);
        if (product != null) {
            product.setStatus(0);
            product.setUpdatedAt(System.currentTimeMillis());
            return productMapper.update(product);
        }
        return 0;
    }

    @Override
    public Product getProductById(Long id) {
        return productMapper.selectById(id);
    }

    @Override
    public List<Product> getAllProducts() {
        return productMapper.selectAll();
    }

    @Override
    public List<Product> getProductsByCategory(String category) {
        return productMapper.selectByCategory(category);
    }

    @Override
    public Map<String, Object> getProductsByPage(Integer page, Integer size, String category) {
        Map<String, Object> result = new HashMap<>();
        int offset = (page - 1) * size;
        List<Product> products = productMapper.selectByPage(offset, size, category);
        int total = productMapper.count(category);
        result.put("list", products);
        result.put("total", total);
        result.put("page", page);
        result.put("size", size);
        result.put("totalPages", (int) Math.ceil((double) total / size));
        return result;
    }

}
