package com.example.ecommerce.controller;

import com.example.ecommerce.common.Result;
import com.example.ecommerce.entity.Product;
import com.example.ecommerce.exception.BusinessException;
import com.example.ecommerce.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/products")
@Validated
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping("/add")
    public Result<Integer> addProduct(@Valid @RequestBody Product product) {
        int result = productService.addProduct(product);
        if (result > 0) {
            return Result.success("添加成功", result);
        }
        throw new BusinessException("添加失败");
    }

    @PutMapping("/update")
    public Result<Integer> updateProduct(@Valid @RequestBody Product product) {
        if (product.getId() == null) {
            throw new BusinessException("商品ID不能为空");
        }
        int result = productService.updateProduct(product);
        if (result > 0) {
            return Result.success("更新成功", result);
        }
        throw new BusinessException("更新失败");
    }

    @DeleteMapping("/delete/{id}")
    public Result<Integer> deleteProduct(@PathVariable @NotNull Long id) {
        int result = productService.deleteProduct(id);
        if (result > 0) {
            return Result.success("删除成功", result);
        }
        throw new BusinessException("删除失败");
    }

    @GetMapping("/query/{id}")
    public Result<Product> getProductById(@PathVariable @NotNull Long id) {
        Product product = productService.getProductById(id);
        if (product != null) {
            return Result.success(product);
        }
        throw new BusinessException(404, "商品不存在");
    }

    @GetMapping("/query")
    public Result<List<Product>> getAllProducts() {
        List<Product> products = productService.getAllProducts();
        return Result.success(products);
    }

    @GetMapping("/query/category")
    public Result<List<Product>> getProductsByCategory(@RequestParam String category) {
        List<Product> products = productService.getProductsByCategory(category);
        return Result.success(products);
    }

    @GetMapping("/query/page")
    public Result<List<Product>> getProductsByPage(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String category) {
        Map<String, Object> result = productService.getProductsByPage(page, size, category);
        @SuppressWarnings("unchecked")
        List<Product> products = (List<Product>) result.get("list");
        result.remove("list");
        return Result.success(products, result);
    }

}