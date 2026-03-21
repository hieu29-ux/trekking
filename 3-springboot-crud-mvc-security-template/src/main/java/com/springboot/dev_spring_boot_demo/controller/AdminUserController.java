package com.springboot.dev_spring_boot_demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.springboot.dev_spring_boot_demo.entity.User;
import com.springboot.dev_spring_boot_demo.service.UserService;

@Controller
@RequestMapping("/admin/users")
public class AdminUserController {
    
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;
    
    @Autowired
    public AdminUserController(UserService userService, PasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
    }
    
    @GetMapping("")
    public String listUsers(Model model) {
        model.addAttribute("users", userService.findAllUsers());
        return "admin/users";
    }
    
    @GetMapping("/edit/{id}")
    public String showFormForUpdate(@PathVariable Long id, Model model) {
        try {
            User user = userService.findById(id);
            model.addAttribute("user", user);
            model.addAttribute("isNewUser", false);
            return "admin/user-form";
        } catch (RuntimeException e) {
            return "redirect:/admin/users";
        }
    }
    
    @GetMapping("/add")
    public String showFormForAdd(Model model) {
        User user = new User();
        model.addAttribute("user", user);
        model.addAttribute("isNewUser", true);
        return "admin/user-form";
    }
    
    @PostMapping("/save")
    public String saveUser(@ModelAttribute("user") User user, RedirectAttributes redirectAttributes) {
        try {
            // Nếu là user mới (không có ID), hãy mã hóa mật khẩu
            if (user.getId() == null) {
                user.setPassword(passwordEncoder.encode(user.getPassword()));
            } else {
                // Lấy user hiện tại từ database
                User existingUser = userService.findById(user.getId());
                
                // Nếu mật khẩu trống, giữ nguyên mật khẩu cũ
                if (user.getPassword() == null || user.getPassword().isEmpty()) {
                    user.setPassword(existingUser.getPassword());
                } else {
                    // Nếu có mật khẩu mới, mã hóa nó
                    user.setPassword(passwordEncoder.encode(user.getPassword()));
                }
            }
            
            userService.saveUser(user);
            redirectAttributes.addFlashAttribute("success", "Lưu thông tin người dùng thành công!");
            return "redirect:/admin/users";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Lỗi: " + e.getMessage());
            return "redirect:/admin/users";
        }
    }
    
    @GetMapping("/delete/{id}")
    public String deleteUser(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            User user = userService.findById(id);
            
            // Không cho phép xóa admin mặc định
            if (user.getUsername().equals("admin")) {
                redirectAttributes.addFlashAttribute("error", "Không thể xóa tài khoản admin mặc định!");
                return "redirect:/admin/users";
            }
            
            userService.deleteById(id);
            redirectAttributes.addFlashAttribute("success", "Xóa người dùng thành công!");
            return "redirect:/admin/users";
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", "Lỗi: " + e.getMessage());
            return "redirect:/admin/users";
        }
    }
} 