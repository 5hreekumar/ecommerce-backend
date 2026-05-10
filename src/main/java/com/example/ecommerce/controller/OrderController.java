package com.example.ecommerce.controller;

import com.example.ecommerce.models.Order;
import com.example.ecommerce.models.OrderStatus;
import com.example.ecommerce.service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/order")
public class OrderController {
    private final OrderService orderService;
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }
    @PostMapping("/place")
    public Order placeOrder(@RequestParam long userId){
        return orderService.placeOrder(userId);
    }
    @GetMapping("/history/{userId}")
    public List<Order> getOrderHistory(@PathVariable long userId){
        return orderService.getOrderHistory(userId);
    }
    @PutMapping("/status/update/{orderId}")
    public Order updateOrderStatus(@PathVariable long orderId, @RequestParam OrderStatus orderStatus){
        return orderService.updateOrderStatus(orderId, orderStatus);
    }

}
