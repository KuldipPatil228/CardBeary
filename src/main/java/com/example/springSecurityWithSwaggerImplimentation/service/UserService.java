package com.example.springSecurityWithSwaggerImplimentation.service;

import com.example.springSecurityWithSwaggerImplimentation.dto.requestDto.UserPageRequestDTO;
import com.example.springSecurityWithSwaggerImplimentation.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.awt.print.Pageable;

@Service
public interface UserService {
   Page<User>getAllUsers(UserPageRequestDTO userPageRequestDTO);

    User findByEmail(String email);
}
