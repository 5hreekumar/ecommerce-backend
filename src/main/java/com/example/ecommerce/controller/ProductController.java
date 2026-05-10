package com.example.ecommerce.controller;

import com.example.ecommerce.models.Product;
import com.example.ecommerce.service.ProductService;
import lombok.Getter;
import lombok.Setter;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import java.util.List;

@RestController
@Getter
@Setter
@RequestMapping("/products")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }
    @PostMapping
    public Product createProduct(@RequestBody Product product){
        throw new RuntimeException("Only admins can create product");
        //return  productService.saveProduct(product);
    }
    @GetMapping("/{id}")
    public Product getProduct(@PathVariable long id){
        return productService.getProductById(id);
    }
    @GetMapping
    public List<Product> getProducts(){
        return productService.getAllProducts();
    }
    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable long id, @RequestBody Product product){
        return productService.updateProduct(id, product);    }

    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable long id){
        productService.deleteProduct(id);
        return "Product deleted";
    }
    @GetMapping("/search")
    public List<Product> searchProducts(@RequestParam String name){
        return productService.searchProducts(name);
    }

    @GetMapping("/page")
    public Page<Product>getProductsbyPage(@RequestParam int page, @RequestParam int size,@RequestParam String sortBy){
        return productService.getProductsbyPage(page, size, sortBy);
    }
}
