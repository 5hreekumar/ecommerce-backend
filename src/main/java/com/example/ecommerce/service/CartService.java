package com.example.ecommerce.service;

import com.example.ecommerce.models.Cart;
import com.example.ecommerce.models.CartItem;
import com.example.ecommerce.models.Product;
import com.example.ecommerce.models.User;
import com.example.ecommerce.repository.CartItemRepository;
import com.example.ecommerce.repository.CartRepository;
import com.example.ecommerce.repository.ProductRepository;
import com.example.ecommerce.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class CartService {
    private final UserRepository userRepository;
    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;
    private final CartRepository cartRepository;

    public CartService(UserRepository userRepository, CartItemRepository cartItemRepository, ProductRepository productRepository, CartRepository cartRepository) {
        this.userRepository = userRepository;
        this.cartItemRepository = cartItemRepository;
        this.productRepository = productRepository;
        this.cartRepository = cartRepository;
    }

    public Cart addtoCart(long userId, long productId, int quantity) {
        User user =userRepository.findById(userId).orElseThrow(()->new RuntimeException("User not found"));
        Product product = productRepository.findById(productId).orElseThrow(()->new RuntimeException("Product not found"));
        Cart cart= cartRepository.findByUser(user).orElseGet(()->{
                Cart newCart=new Cart();
                newCart.setUser(user);
                return cartRepository.save(newCart);});
        CartItem cartItem = cartItemRepository.findByCartAndProduct(cart,product).orElseGet(()->{
                CartItem newCartItem=new CartItem();
                newCartItem.setCart(cart);
                newCartItem.setProduct(product);
                newCartItem.setQuantity(0);
                newCartItem.setDiscount(0);
                return newCartItem;});
        cartItem.setQuantity(quantity+cartItem.getQuantity());
        cartItemRepository.save(cartItem);
        return cart;
        }
        public void removeFromCart(long cartItemId){
            cartItemRepository.deleteById(cartItemId);}
        public Cart getCart(long userId){
                User user=userRepository.findById(userId).orElseThrow(()->new RuntimeException("User not found"));
                Cart cart=cartRepository.findByUser(user).orElseThrow(()->new RuntimeException("Cart not found"));
                return cart;            }
        public double getCartTotal(long userId){
            Cart cart= getCart(userId);
            double total=0;
            for(CartItem cartItem:cart.getCartItems()){
                total=total+cartItem.getProduct().getPrice()*cartItem.getQuantity();}
                return total;
            }}