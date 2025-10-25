package com.example.springSecurityWithSwaggerImplimentation.service;

import com.example.springSecurityWithSwaggerImplimentation.entity.SellerProfile;
import com.example.springSecurityWithSwaggerImplimentation.entity.User;
import org.springframework.stereotype.Service;
import java.util.Optional;


@Service
public interface SellerProfileService {

    SellerProfile createOrUpdateProfile(User seller, SellerProfile profile);

    Optional<SellerProfile> getByUserId(Long userId);

}
