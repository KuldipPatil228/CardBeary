package com.example.springSecurityWithSwaggerImplimentation.controller;

import com.example.springSecurityWithSwaggerImplimentation.dto.requestDto.UserPageRequestDTO;
import com.example.springSecurityWithSwaggerImplimentation.entity.User;
import com.example.springSecurityWithSwaggerImplimentation.service.serviceImpl.UserServiceImpl;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    private UserServiceImpl userServiceImpl;


    public UserController(UserServiceImpl userServiceImpl) {
        this.userServiceImpl = userServiceImpl;
    }

    @GetMapping("/User/getAllUsers")
    public Page<User> getAllUsers(UserPageRequestDTO userPageRequestDTO){
        Page<User> allUsers = userServiceImpl.getAllUsers(userPageRequestDTO);
        return allUsers;
    }

}
