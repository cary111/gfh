package com.example.ecommerce.service.impl;

import com.example.ecommerce.entity.Order;
import com.example.ecommerce.mapper.OrderMapper;
import com.example.ecommerce.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderMapper orderMapper;

    @Override
    public int createOrder(Order order) {
        long now = System.currentTimeMillis();
        order.setOrderNo(UUID.randomUUID().toString().replace("-", "").substring(0, 16));
        order.setStatus("pending");
        order.setCreatedAt(now);
        order.setUpdatedAt(now);
        return orderMapper.insert(order);
    }

    @Override
    public int updateOrder(Order order) {
        order.setUpdatedAt(System.currentTimeMillis());
        return orderMapper.update(order);
    }

    @Override
    public int deleteOrder(Long id) {
        return orderMapper.deleteById(id);
    }

    @Override
    public Order getOrderById(Long id) {
        return orderMapper.selectById(id);
    }

    @Override
    public List<Order> getOrdersByUserId(Long userId) {
        return orderMapper.selectByUserId(userId);
    }

    @Override
    public Map<String, Object> getOrdersByPage(Long userId, Integer page, Integer size) {
        Map<String, Object> result = new HashMap<>();
        int offset = (page - 1) * size;
        List<Order> orders = orderMapper.selectByPage(userId, offset, size);
        int total = orderMapper.countByUserId(userId);
        result.put("list", orders);
        result.put("total", total);
        result.put("page", page);
        result.put("size", size);
        result.put("totalPages", (int) Math.ceil((double) total / size));
        return result;
    }

}
