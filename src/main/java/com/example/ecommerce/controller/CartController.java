package com.example.ecommerce.controller;


import com.example.ecommerce.models.Cart;
import com.example.ecommerce.service.CartService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cart")
public class CartController {
    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @PostMapping("/add")
    public Cart addtoCart(@RequestParam Long userId, @RequestParam long productId, @RequestParam int quantity) {
        return cartService.addtoCart(userId,productId,quantity);
    }
    @DeleteMapping("/remove/{id}")
    public String removeFromCart(@PathVariable Long id){
        cartService.removeFromCart(id);
        return "Removed From Cart";
    }
    @GetMapping("/{userId}")
    public Cart getCart(@PathVariable Long userId){
        return cartService.getCart(userId);
    }
    @GetMapping("/{userId}/total")
    public double getCartTotal(@PathVariable Long userId){
        return cartService.getCartTotal(userId);
    }

}
