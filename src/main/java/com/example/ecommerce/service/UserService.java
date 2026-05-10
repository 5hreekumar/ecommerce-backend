package com.example.ecommerce.service;

import com.example.ecommerce.Dto.UserResponse;
import com.example.ecommerce.config.JwtUtil;
import com.example.ecommerce.models.User;
import com.example.ecommerce.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

@Service
public class UserService {
    private final UserRepository userRepository;
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    public User saveUser(User user){
        return userRepository.save(user);
    }

    public UserResponse registerUser(User user){
        if(userRepository.findByEmail(user.getEmail()).isPresent())
            throw new RuntimeException("User already exists");
        user.setRole("USER");
        userRepository.save(user);
        UserResponse userResponse = new UserResponse();
        userResponse.setEmail(user.getEmail());
        userResponse.setName(user.getName());
        userResponse.setId(user.getId());
        return userResponse;
    }
    public String loginUser(String email,String password){
        User user=userRepository.findByEmail(email).orElseThrow(()->new RuntimeException("User not found"));
        if(!user.getPassword().equals(password)){
            throw new RuntimeException("Wrong password");
        }
        return JwtUtil.generateToken(user.getEmail());
    }
    public UserResponse getUserById(@PathVariable Long id){

       User user=userRepository.findById(id).orElseThrow(()->new RuntimeException("User not found"));
       UserResponse userResponse = new UserResponse();
       userResponse.setEmail(user.getEmail());
       userResponse.setId(user.getId());
       userResponse.setName(user.getName());
       return userResponse;

    }
    public UserResponse updateUser(long id, User user){
        User existing=userRepository.findById(id).orElseThrow(()->new RuntimeException("User not found"));
        existing.setName(user.getName());
        existing.setPassword(user.getPassword());
        userRepository.save(existing);
        UserResponse userResponse = new UserResponse();
        userResponse.setEmail(user.getEmail());
        userResponse.setId(user.getId());
        userResponse.setName(user.getName());
        return userResponse;
    }
}
