package com.springboot.dev_spring_boot_demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/contact")
public class ContactController {

    @GetMapping("")
    public String showContactPage() {
        return "default/contact";
    }

    @PostMapping("/send")
    public String sendContactForm(
            @RequestParam("name") String name,
            @RequestParam("email") String email,
            @RequestParam("phone") String phone,
            @RequestParam("subject") String subject,
            @RequestParam("message") String message,
            RedirectAttributes redirectAttributes) {

        try {
            // Mã xử lý gửi liên hệ thực tế sẽ được thêm sau
            // Ví dụ: gửi email hoặc lưu vào cơ sở dữ liệu

            System.out.println("Thông tin liên hệ mới:");
            System.out.println("Tên: " + name);
            System.out.println("Email: " + email);
            System.out.println("Điện thoại: " + phone);
            System.out.println("Tiêu đề: " + subject);
            System.out.println("Nội dung: " + message);

            // Giả lập xử lý thành công
            redirectAttributes.addAttribute("success", true);
            return "redirect:/contact";
        } catch (Exception e) {
            redirectAttributes.addAttribute("error", "Đã xảy ra lỗi khi gửi tin nhắn. Vui lòng thử lại sau.");
            return "redirect:/contact";
        }
    }
}