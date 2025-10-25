package com.example.springSecurityWithSwaggerImplimentation.service;

import com.example.springSecurityWithSwaggerImplimentation.entity.Product;
import com.example.springSecurityWithSwaggerImplimentation.entity.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ProductService {
    // Save or update a product
    Product saveProduct(Product product);

    // Get product by ID
    Product getProductById(Long id);

    // Get all products for a seller
    List<Product> getProductsBySeller(User seller);

    // Delete a product by ID
    void deleteProduct(Long id);
}
