package com.example.ecommerce.mapper;

import com.example.ecommerce.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface UserMapper {

    int insert(User user);

    int update(User user);

    User selectById(Long id);

    User selectByUsername(String username);

    User selectByToken(@Param("token") String token, @Param("now") Long now);

}