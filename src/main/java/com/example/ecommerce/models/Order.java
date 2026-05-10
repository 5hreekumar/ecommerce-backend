package com.example.ecommerce.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name = "orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Enumerated(EnumType.STRING)
    private OrderStatus orderStatus;
    private double totalPrice;
    private double totalDiscount;
    @ManyToOne
    private User user;
    private LocalDateTime orderDate;
    @OneToMany(mappedBy="order",cascade=CascadeType.ALL)
    private List<OrderItem> orderItem;

}
