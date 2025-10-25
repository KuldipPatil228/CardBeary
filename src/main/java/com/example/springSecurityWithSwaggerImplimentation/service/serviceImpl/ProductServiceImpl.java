package com.example.springSecurityWithSwaggerImplimentation.service.serviceImpl;

import com.example.springSecurityWithSwaggerImplimentation.entity.Product;
import com.example.springSecurityWithSwaggerImplimentation.entity.User;
import com.example.springSecurityWithSwaggerImplimentation.repo.ProductRepository;
import com.example.springSecurityWithSwaggerImplimentation.service.ProductService;
import org.springframework.stereotype.Component;

import java.util.List;


@Component
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // Save or update product
    // Save or update product
    @Override
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    // Get product by ID
    @Override
    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    // Get all products for a seller
    @Override
    public List<Product> getProductsBySeller(User seller) {
        return productRepository.findBySeller(seller);
    }

    // Delete product
    @Override
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }


}
