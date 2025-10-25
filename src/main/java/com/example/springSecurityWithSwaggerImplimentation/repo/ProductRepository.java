package com.example.springSecurityWithSwaggerImplimentation.repo;

import com.example.springSecurityWithSwaggerImplimentation.entity.Product;
import com.example.springSecurityWithSwaggerImplimentation.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {
    List<Product> findBySeller(User seller);

}
