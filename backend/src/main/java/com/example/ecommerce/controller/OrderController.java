package com.example.ecommerce.controller;

import com.example.ecommerce.common.Result;
import com.example.ecommerce.entity.Order;
import com.example.ecommerce.entity.User;
import com.example.ecommerce.exception.BusinessException;
import com.example.ecommerce.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
@Validated
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/add")
    public Result<Integer> createOrder(@Valid @RequestBody Order order, HttpServletRequest request) {
        User user = (User) request.getAttribute("user");
        if (user != null) {
            order.setUserId(user.getId());
        }
        int result = orderService.createOrder(order);
        if (result > 0) {
            return Result.success("下单成功", result);
        }
        throw new BusinessException("下单失败");
    }

    @PutMapping("/update")
    public Result<Integer> updateOrder(@Valid @RequestBody Order order) {
        if (order.getId() == null) {
            throw new BusinessException("订单ID不能为空");
        }
        int result = orderService.updateOrder(order);
        if (result > 0) {
            return Result.success("更新成功", result);
        }
        throw new BusinessException("更新失败");
    }

    @DeleteMapping("/delete/{id}")
    public Result<Integer> deleteOrder(@PathVariable @NotNull Long id) {
        int result = orderService.deleteOrder(id);
        if (result > 0) {
            return Result.success("删除成功", result);
        }
        throw new BusinessException("删除失败");
    }

    @GetMapping("/query/{id}")
    public Result<Order> getOrderById(@PathVariable @NotNull Long id) {
        Order order = orderService.getOrderById(id);
        if (order != null) {
            return Result.success(order);
        }
        throw new BusinessException(404, "订单不存在");
    }

    @GetMapping("/query")
    public Result<List<Order>> getOrdersByUserId(HttpServletRequest request) {
        User user = (User) request.getAttribute("user");
        if (user == null) {
            throw new BusinessException(401, "未登录");
        }
        List<Order> orders = orderService.getOrdersByUserId(user.getId());
        return Result.success(orders);
    }

    @GetMapping("/query/page")
    public Result<List<Order> > getOrdersByPage(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            HttpServletRequest request) {
        User user = (User) request.getAttribute("user");
        if (user == null) {
            throw new BusinessException(401, "未登录");
        }
        Map<String, Object> result = orderService.getOrdersByPage(user.getId(), page, size);
        @SuppressWarnings("unchecked")
        List<Order> orders = (List<Order>) result.get("list");
        result.remove("list");
        return Result.success(orders, result);
    }

}