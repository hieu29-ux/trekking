package com.springboot.dev_spring_boot_demo.service;

import java.util.List;

import com.springboot.dev_spring_boot_demo.entity.User;
import com.springboot.dev_spring_boot_demo.security.UserRegistrationDTO;

public interface UserService {
    
    User findByUsername(String username);
    
    boolean existsByUsername(String username);
    
    boolean existsByEmail(String email);
    
    User registerNewUser(UserRegistrationDTO registrationDTO);
    
    // Các phương thức mới
    List<User> findAllUsers();
    
    User findById(Long id);
    
    User saveUser(User user);
    
    void deleteById(Long id);
} 