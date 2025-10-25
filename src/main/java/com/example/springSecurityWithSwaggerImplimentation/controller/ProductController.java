package com.example.springSecurityWithSwaggerImplimentation.controller;
import com.example.springSecurityWithSwaggerImplimentation.service.serviceImpl.ProductServiceImpl;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {

    private final ProductServiceImpl productServiceImpl;

    public ProductController(ProductServiceImpl productServiceImpl) {
        this.productServiceImpl = productServiceImpl;
    }

}
