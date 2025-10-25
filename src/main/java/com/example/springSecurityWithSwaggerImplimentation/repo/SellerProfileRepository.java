package com.example.springSecurityWithSwaggerImplimentation.repo;

import com.example.springSecurityWithSwaggerImplimentation.entity.SellerProfile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SellerProfileRepository extends JpaRepository<SellerProfile, Long> {
    SellerProfile findByUserId(Long userId);
}