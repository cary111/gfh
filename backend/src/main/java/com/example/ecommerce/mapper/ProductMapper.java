package com.example.ecommerce.mapper;

import com.example.ecommerce.entity.Product;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ProductMapper {

    int insert(Product product);

    int update(Product product);

    int deleteById(Long id);

    Product selectById(Long id);

    List<Product> selectAll();

    List<Product> selectByCategory(String category);

    List<Product> selectByPage(
            @Param("offset") Integer offset,
            @Param("limit") Integer limit,
            @Param("category") String category
    );

    int count(@Param("category") String category);

}
