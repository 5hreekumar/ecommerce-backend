package com.example.ecommerce.service;

import com.example.ecommerce.models.Product;
import com.example.ecommerce.repository.ProductRepository;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.*;
import java.util.List;

@Getter
@Setter
@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }
    public Product getProductById(long id) {
        return productRepository.findById(id).orElseThrow(()->new RuntimeException("Product not found"));
    }
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
    public Product updateProduct(long id, Product product) {
        Product existing = getProductById(id);
        existing.setName(product.getName());
        existing.setDescription(product.getDescription());
        existing.setPrice(product.getPrice());
        existing.setImage(product.getImage());
        return productRepository.save(existing);
    }
    public void deleteProduct(long id) {
        Product existing = getProductById(id);
        productRepository.delete(existing);
    }
    public List<Product> searchProducts(String name) {
        return productRepository.findByNameContainingIgnoreCase(name);
    }

    public Page<Product> getProductsbyPage(int page, int size, String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        return productRepository.findAll(pageable);
    }
}

