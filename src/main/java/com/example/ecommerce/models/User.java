package com.example.ecommerce.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import jakarta.validation.constraints.*;
@Entity
@Getter
@Setter
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message="User name is required")
    private String name;
    @Email(message="Invalid email format")
    @NotBlank(message="Email is required")
    private String email;
    @Size(min=4,message="Minimum 4 characters required")
    private String password;
    private String role;
    @OneToOne(mappedBy="user")
    @JsonIgnore
    private Cart cart;



}
