package com.example.ecommerce.service;

import com.example.ecommerce.models.*;
import com.example.ecommerce.repository.CartRepository;
import com.example.ecommerce.repository.OrderRepository;
import com.example.ecommerce.repository.ProductRepository;
import com.example.ecommerce.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    private final UserRepository userRepository;
    private final CartRepository cartRepository;
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    public OrderService(UserRepository userRepository, CartRepository cartRepository, OrderRepository orderRepository, ProductRepository productRepository) {
        this.userRepository = userRepository;
        this.cartRepository = cartRepository;
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
    }

    public Order placeOrder(long userId) {
        User user=userRepository.findById(userId).orElseThrow(()->new RuntimeException("User not found"));
        Cart cart=cartRepository.findByUser(user).orElseThrow(()->new RuntimeException("Cart not found"));
        Order order=new Order();
        order.setUser(user);
        order.setOrderStatus(OrderStatus.placed);
        order.setTotalDiscount(0.0);
        List<OrderItem> orderItemList=new ArrayList<>();
        double totalPrice = 0;
        for(CartItem cartItem:cart.getCartItems()){
            Product product=cartItem.getProduct();
            if(cartItem.getQuantity()>product.getQuantity()){
                throw new RuntimeException("Quantity exceeds stock limit "+cartItem.getProduct().getName());
            }
            product.setQuantity(product.getQuantity()-cartItem.getQuantity());
            productRepository.save(product);

            OrderItem orderItem=new OrderItem();
            orderItem.setOrder(order);
            orderItem.setProduct(product);
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setPriceAtPurchase(cartItem.getProduct().getPrice()*cartItem.getQuantity());
            orderItemList.add(orderItem);
            totalPrice+=product.getPrice()*cartItem.getQuantity();
        }
        order.setTotalPrice(totalPrice);
        order.setOrderDate(LocalDateTime.now());
        order.setOrderItem(orderItemList);
        Order savedOrder=orderRepository.save(order);
        cart.getCartItems().clear();
        cartRepository.save(cart);
        return savedOrder;
    }
    public List<Order>getOrderHistory(long userId) {
        User user=userRepository.findById(userId).orElseThrow(()->new RuntimeException("User not found"));
        return orderRepository.findByUser(user);
    }
    public Order updateOrderStatus(long orderId, OrderStatus orderStatus) {
        Order order=orderRepository.findById(orderId).orElseThrow(()->new RuntimeException("Order not found"));
        order.setOrderStatus(orderStatus);
        return orderRepository.save(order);
    }
}
