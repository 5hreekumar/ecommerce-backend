package com.example.ecommerce.controller;

import com.example.ecommerce.Dto.UserResponse;
import com.example.ecommerce.models.User;
import com.example.ecommerce.service.UserService;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;
    public UserController(UserService userService) {
        this.userService = userService;
    }
    @PostMapping
    public User createUser(@RequestBody User user){
        return  userService.saveUser(user);
    }
    @PostMapping("/login")
    public String login(@RequestBody User user){
        return userService.loginUser(user.getEmail(), user.getPassword());
    }
    @PostMapping("/register")
    public UserResponse register(@Valid @RequestBody User user){
        return userService.registerUser(user);
    }
    @GetMapping("/{id}")
    public UserResponse getUser(@PathVariable long id){
        return userService.getUserById(id);
    }
    @PutMapping("/{id}")
    public UserResponse updateUser(@PathVariable long id,@RequestBody User user){
         return userService.updateUser(id,user);
    }
}

