package com.springboot.dev_spring_boot_demo.controller;

import java.security.Principal;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.springboot.dev_spring_boot_demo.entity.Booking;
import com.springboot.dev_spring_boot_demo.entity.Trek;
import com.springboot.dev_spring_boot_demo.entity.User;
import com.springboot.dev_spring_boot_demo.service.BookingService;
import com.springboot.dev_spring_boot_demo.service.TrekService;
import com.springboot.dev_spring_boot_demo.service.UserService;

@Controller
@RequestMapping("/booking")
public class BookingController {

    private final BookingService bookingService;
    private final TrekService trekService;
    private final UserService userService;

    @Autowired
    public BookingController(BookingService bookingService, TrekService trekService, UserService userService) {
        this.bookingService = bookingService;
        this.trekService = trekService;
        this.userService = userService;
    }

    @GetMapping("/trek/{trekId}")
    public String showBookingPage(@PathVariable Long trekId, Model model, Principal principal) {
        // Kiểm tra xem người dùng đã đăng nhập chưa
        if (principal == null) {
            return "redirect:/login?redirect=/booking/trek/" + trekId;
        }
        
        try {
            Trek trek = trekService.findById(trekId);
            User user = userService.findByUsername(principal.getName());
            
            model.addAttribute("trek", trek);
            model.addAttribute("user", user);
            
            return "default/booking";
        } catch (RuntimeException e) {
            return "redirect:/upcoming-treks";
        }
    }

    @PostMapping("/create")
    public String createBooking(@RequestParam Long trekId, Principal principal, RedirectAttributes redirectAttributes) {
        try {
            if (principal == null) {
                return "redirect:/login";
            }
            
            Trek trek = trekService.findById(trekId);
            User user = userService.findByUsername(principal.getName());
            
            Booking booking = bookingService.createBooking(user, trek, trek.getPrice());
            
            redirectAttributes.addFlashAttribute("success", "Đăng ký thành công! Vui lòng hoàn tất thanh toán.");
            return "redirect:/booking/payment/" + booking.getId();
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", "Có lỗi xảy ra khi đặt vé: " + e.getMessage());
            return "redirect:/trek/" + trekId;
        }
    }

    @GetMapping("/payment/{bookingId}")
    public String showPaymentPage(@PathVariable Long bookingId, Model model, Principal principal) {
        try {
            Booking booking = bookingService.findById(bookingId);
            
            // Kiểm tra xem booking có thuộc về người dùng hiện tại không
            if (principal == null || !booking.getUser().getUsername().equals(principal.getName())) {
                return "redirect:/upcoming-treks";
            }
            
            model.addAttribute("booking", booking);
            model.addAttribute("trek", booking.getTrek());
            
            return "default/payment";
        } catch (RuntimeException e) {
            return "redirect:/upcoming-treks";
        }
    }

    @PostMapping("/payment/process")
    public String processPayment(
            @RequestParam Long bookingId,
            @RequestParam String cardNumber,
            @RequestParam String cardName,
            @RequestParam String expiryDate,
            @RequestParam String cvv,
            Principal principal,
            RedirectAttributes redirectAttributes) {
        
        try {
            Booking booking = bookingService.findById(bookingId);
            
            // Kiểm tra xem booking có thuộc về người dùng hiện tại không
            if (principal == null || !booking.getUser().getUsername().equals(principal.getName())) {
                return "redirect:/upcoming-treks";
            }
            
            // Giả lập quá trình thanh toán thành công
            String transactionId = UUID.randomUUID().toString();
            
            // Cập nhật trạng thái thanh toán
            booking = bookingService.completePayment(bookingId, transactionId);
            
            redirectAttributes.addFlashAttribute("success", "Thanh toán thành công. Cảm ơn bạn đã đặt vé!");
            return "redirect:/booking/confirmation/" + booking.getId();
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", "Có lỗi xảy ra khi thanh toán: " + e.getMessage());
            return "redirect:/booking/payment/" + bookingId;
        }
    }

    @GetMapping("/confirmation/{bookingId}")
    public String showConfirmationPage(@PathVariable Long bookingId, Model model, Principal principal) {
        try {
            Booking booking = bookingService.findById(bookingId);
            
            // Kiểm tra xem booking có thuộc về người dùng hiện tại không
            if (principal == null || !booking.getUser().getUsername().equals(principal.getName())) {
                return "redirect:/upcoming-treks";
            }
            
            model.addAttribute("booking", booking);
            model.addAttribute("trek", booking.getTrek());
            
            return "default/booking-confirmation";
        } catch (RuntimeException e) {
            return "redirect:/upcoming-treks";
        }
    }

    @GetMapping("/history")
    public String showBookingHistory(Model model, Principal principal) {
        if (principal == null) {
            return "redirect:/login";
        }
        
        User user = userService.findByUsername(principal.getName());
        model.addAttribute("bookings", bookingService.findByUser(user));
        
        return "default/booking-history";
    }
    
    @GetMapping("/cancel/{id}")
    public String cancelBooking(@PathVariable Long id, Principal principal, RedirectAttributes redirectAttributes) {
        try {
            Booking booking = bookingService.findById(id);
            
            // Kiểm tra xem booking có thuộc về người dùng hiện tại không
            if (principal == null || !booking.getUser().getUsername().equals(principal.getName())) {
                return "redirect:/booking/history";
            }
            
            // Chỉ cho phép hủy đơn đặt vé có trạng thái PENDING
            if (!"PENDING".equals(booking.getPaymentStatus())) {
                redirectAttributes.addFlashAttribute("error", "Chỉ có thể hủy đơn đặt vé chưa thanh toán");
                return "redirect:/booking/history";
            }
            
            bookingService.cancelBooking(id);
            redirectAttributes.addFlashAttribute("success", "Hủy đơn đặt vé thành công");
            return "redirect:/booking/history";
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", "Có lỗi xảy ra khi hủy đơn đặt vé: " + e.getMessage());
            return "redirect:/booking/history";
        }
    }
} 