package com.example.ecommerce.service;

import com.example.ecommerce.entity.Order;

import java.util.List;
import java.util.Map;

public interface OrderService {

    int createOrder(Order order);

    int updateOrder(Order order);

    int deleteOrder(Long id);

    Order getOrderById(Long id);

    List<Order> getOrdersByUserId(Long userId);

    Map<String, Object> getOrdersByPage(Long userId, Integer page, Integer size);

}
