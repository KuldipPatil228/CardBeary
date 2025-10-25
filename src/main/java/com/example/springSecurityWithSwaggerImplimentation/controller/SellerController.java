package com.example.springSecurityWithSwaggerImplimentation.controller;

import com.example.springSecurityWithSwaggerImplimentation.service.serviceImpl.UserServiceImpl;
import org.springframework.web.bind.annotation.RestController;
import com.example.springSecurityWithSwaggerImplimentation.entity.Product;
import com.example.springSecurityWithSwaggerImplimentation.entity.SellerProfile;
import com.example.springSecurityWithSwaggerImplimentation.entity.User;
import com.example.springSecurityWithSwaggerImplimentation.service.ProductService;
import com.example.springSecurityWithSwaggerImplimentation.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/seller")
@PreAuthorize("hasRole('SELLER')")
public class SellerController {

    private final UserService userService;
    private final ProductService productService;
    private  final UserServiceImpl userServiceImpl;
    public SellerController(UserService userService,
                            ProductService productService, UserServiceImpl userServiceImpl) {
        this.userService = userService;
        this.productService = productService;
        this.userServiceImpl = userServiceImpl;
    }

    // ===============================
    // Seller Profile Endpoints
    // ===============================

    @PostMapping("/profile")
    public ResponseEntity<SellerProfile> createOrUpdateProfile(@RequestBody SellerProfile profile,
                                                               Authentication auth) {
        User seller = userService.findByEmail(auth.getName());
        SellerProfile saved = userServiceImpl.createSellerProfile(seller, profile);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/profile")
    public ResponseEntity<SellerProfile> getProfile(Authentication auth) {
        User seller = userService.findByEmail(auth.getName());
        return userServiceImpl.getSellerProfileByUserId(seller.getId())
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ===============================
    // Product Endpoints
    // ===============================

    @PostMapping("/products")
    public ResponseEntity<Product> addProduct(@RequestBody Product product,
                                              Authentication auth) {
        User seller = userService.findByEmail(auth.getName());
        product.setSeller(seller); // attach seller to product
        Product saved = productService.saveProduct(product);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/products")
    public ResponseEntity<List<Product>> getMyProducts(Authentication auth) {
        User seller = userService.findByEmail(auth.getName());
        List<Product> products = productService.getProductsBySeller(seller);
        return ResponseEntity.ok(products);
    }

    @PutMapping("/products/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id,
                                                 @RequestBody Product updatedProduct,
                                                 Authentication auth) {
        User seller = userService.findByEmail(auth.getName());
        Product product = productService.getProductById(id);

        if (!product.getSeller().getId().equals(seller.getId())) {
            return ResponseEntity.status(403).build(); // forbidden
        }

        product.setName(updatedProduct.getName());
        product.setPrice(updatedProduct.getPrice());
        product.setDescription(updatedProduct.getDescription());
        product.setProductCategory(updatedProduct.getProductCategory());

        Product saved = productService.saveProduct(product);
        return ResponseEntity.ok(saved);
    }

    @DeleteMapping("/products/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id,
                                                Authentication auth) {
        User seller = userService.findByEmail(auth.getName());
        Product product = productService.getProductById(id);

        if (!product.getSeller().getId().equals(seller.getId())) {
            return ResponseEntity.status(403).body("Forbidden: You can delete only your own products");
        }

        productService.deleteProduct(id);
        return ResponseEntity.ok("Product deleted successfully");
    }
}

