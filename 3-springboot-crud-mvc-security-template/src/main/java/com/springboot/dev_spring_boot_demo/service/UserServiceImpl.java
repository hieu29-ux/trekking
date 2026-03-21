package com.springboot.dev_spring_boot_demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.springboot.dev_spring_boot_demo.dao.UserRepository;
import com.springboot.dev_spring_boot_demo.entity.User;
import com.springboot.dev_spring_boot_demo.security.UserRegistrationDTO;

@Service
public class UserServiceImpl implements UserService {
    
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    
    @Autowired
    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }
    
    @Override
    public User findByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElse(null);
    }
    
    @Override
    public boolean existsByUsername(String username) {
        return userRepository.existsByUsername(username);
    }
    
    @Override
    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }
    
    @Override
    public User registerNewUser(UserRegistrationDTO registrationDTO) {
        // Kiểm tra xem username và email đã tồn tại chưa
        if (existsByUsername(registrationDTO.getUsername())) {
            throw new RuntimeException("Tên đăng nhập đã tồn tại");
        }
        
        if (existsByEmail(registrationDTO.getEmail())) {
            throw new RuntimeException("Email đã được sử dụng");
        }
        
        // Mã hóa mật khẩu
        String encodedPassword = passwordEncoder.encode(registrationDTO.getPassword());
        
        // Tạo user mới
        User user = new User(
                registrationDTO.getUsername(),
                encodedPassword,
                registrationDTO.getFullName(),
                registrationDTO.getEmail(),
                "ROLE_USER"
        );
        
        // Lưu vào database
        return userRepository.save(user);
    }
    
    @Override
    public List<User> findAllUsers() {
        return userRepository.findAll();
    }
    
    @Override
    public User findById(Long id) {
        Optional<User> result = userRepository.findById(id);
        if (result.isPresent()) {
            return result.get();
        } else {
            throw new RuntimeException("Không tìm thấy người dùng có ID: " + id);
        }
    }
    
    @Override
    public User saveUser(User user) {
        // Kiểm tra user đã tồn tại, nếu đang update
        if (user.getId() != null) {
            User existingUser = findById(user.getId());
            
            // Kiểm tra xem username hoặc email đã được sử dụng bởi tài khoản khác chưa
            if (!existingUser.getUsername().equals(user.getUsername()) && 
                existsByUsername(user.getUsername())) {
                throw new RuntimeException("Tên đăng nhập đã tồn tại");
            }
            
            if (!existingUser.getEmail().equals(user.getEmail()) && 
                existsByEmail(user.getEmail())) {
                throw new RuntimeException("Email đã được sử dụng");
            }
        } else {
            // Đang tạo mới
            if (existsByUsername(user.getUsername())) {
                throw new RuntimeException("Tên đăng nhập đã tồn tại");
            }
            
            if (existsByEmail(user.getEmail())) {
                throw new RuntimeException("Email đã được sử dụng");
            }
        }
        
        return userRepository.save(user);
    }
    
    @Override
    public void deleteById(Long id) {
        User user = findById(id);
        userRepository.deleteById(id);
    }
} 