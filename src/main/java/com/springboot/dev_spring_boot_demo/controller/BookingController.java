package com.springboot.dev_spring_boot_demo.controller;

import java.security.Principal;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.springboot.dev_spring_boot_demo.entity.Booking;
import com.springboot.dev_spring_boot_demo.entity.Trek;
import com.springboot.dev_spring_boot_demo.entity.User;
import com.springboot.dev_spring_boot_demo.service.BookingService;
import com.springboot.dev_spring_boot_demo.service.TrekService;
import com.springboot.dev_spring_boot_demo.service.UserService;

@Controller
public class BookingController {

    @Autowired
    private TrekService trekService;
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private BookingService bookingService;
    
    // Hiển thị form đặt tour
    @GetMapping("/booking/{trekId}")
    public String showBookingForm(@PathVariable Long trekId, Model model, Principal principal) {
        Optional<Trek> trekOpt = trekService.findTrekById(trekId);
        
        if (!trekOpt.isPresent()) {
            return "redirect:/treks?error=Trek+not+found";
        }
        
        Trek trek = trekOpt.get();
        
        // Kiểm tra xem nếu tour không còn available
        if (!trek.isAvailable()) {
            return "redirect:/treks?error=Trek+is+not+available";
        }
        
        User user = new User();
        
        // Nếu người dùng đã đăng nhập, lấy thông tin người dùng
        if (principal != null) {
            Optional<User> userOpt = userService.findUserByUsername(principal.getName());
            if (userOpt.isPresent()) {
                user = userOpt.get();
            }
        }
        
        Booking booking = new Booking();
        booking.setTrek(trek);
        booking.setUser(user);
        booking.setNumberOfParticipants(1); // Mặc định 1 người
        
        model.addAttribute("trek", trek);
        model.addAttribute("booking", booking);
        
        return "default/booking";
    }
    
    // Xử lý đăng ký đặt tour
    @PostMapping("/booking/submit")
    public String submitBooking(@ModelAttribute Booking booking, RedirectAttributes redirectAttributes) {
        // Lấy thông tin trek từ ID
        Optional<Trek> trekOpt = trekService.findTrekById(booking.getTrek().getId());
        
        if (!trekOpt.isPresent()) {
            redirectAttributes.addFlashAttribute("error", "Không tìm thấy tour đã chọn");
            return "redirect:/treks";
        }
        
        Trek trek = trekOpt.get();
        
        // Kiểm tra số lượng người
        if (booking.getNumberOfParticipants() > trek.getMaxGroupSize()) {
            redirectAttributes.addFlashAttribute("error", "Số người vượt quá giới hạn của tour");
            return "redirect:/booking/" + trek.getId();
        }
        
        // Lưu hoặc cập nhật thông tin người dùng
        User user = booking.getUser();
        user = userService.saveUser(user);
        
        // Tạo booking
        Booking newBooking = bookingService.createBooking(user, trek, booking.getNumberOfParticipants());
        newBooking.setNotes(booking.getNotes());
        bookingService.saveBooking(newBooking);
        
        // Chuyển hướng đến trang xác nhận đặt tour
        return "redirect:/booking/confirmation/" + newBooking.getId();
    }
    
    // Hiển thị trang xác nhận đặt tour
    @GetMapping("/booking/confirmation/{id}")
    public String showConfirmation(@PathVariable Long id, Model model) {
        Optional<Booking> bookingOpt = bookingService.findBookingById(id);
        
        if (!bookingOpt.isPresent()) {
            return "redirect:/treks?error=Booking+not+found";
        }
        
        model.addAttribute("booking", bookingOpt.get());
        return "default/booking-confirmation";
    }
    
    // Hiển thị trang thanh toán
    @GetMapping("/payment/{id}")
    public String showPaymentPage(@PathVariable Long id, Model model) {
        Optional<Booking> bookingOpt = bookingService.findBookingById(id);
        
        if (!bookingOpt.isPresent()) {
            return "redirect:/bookings?error=Booking+not+found";
        }
        
        Booking booking = bookingOpt.get();
        
        // Kiểm tra nếu đã thanh toán rồi
        if ("COMPLETED".equals(booking.getPaymentStatus())) {
            return "redirect:/booking/confirmation/" + id + "?info=Already+paid";
        }
        
        model.addAttribute("booking", booking);
        return "default/payment";
    }
    
    // Xử lý yêu cầu thanh toán
    @PostMapping("/payment/process/{id}")
    public String processPayment(
            @PathVariable Long id, 
            @RequestParam("paymentMethod") String paymentMethod,
            @RequestParam(value = "transactionId", required = false) String transactionId,
            RedirectAttributes redirectAttributes) {
        
        Optional<Booking> bookingOpt = bookingService.findBookingById(id);
        
        if (!bookingOpt.isPresent()) {
            redirectAttributes.addFlashAttribute("error", "Không tìm thấy thông tin đặt tour");
            return "redirect:/bookings";
        }
        
        Booking booking = bookingOpt.get();
        
        // Xử lý theo phương thức thanh toán
        if ("bank_transfer".equals(paymentMethod)) {
            if (transactionId == null || transactionId.trim().isEmpty()) {
                redirectAttributes.addFlashAttribute("error", "Vui lòng cung cấp mã giao dịch");
                return "redirect:/payment/" + id;
            }
            
            // Xác nhận thanh toán
            booking = bookingService.confirmPayment(id, transactionId);
            
        } else if ("credit_card".equals(paymentMethod)) {
            // Giả lập thanh toán thẻ thành công
            booking = bookingService.confirmPayment(id, "CC-" + System.currentTimeMillis());
            
        } else if ("e_wallet".equals(paymentMethod)) {
            // Giả lập thanh toán ví điện tử thành công
            booking = bookingService.confirmPayment(id, "EW-" + System.currentTimeMillis());
        }
        
        // Chuyển hướng đến trang xác nhận đặt tour
        redirectAttributes.addFlashAttribute("success", "Thanh toán thành công");
        return "redirect:/booking/confirmation/" + id;
    }
    
    // Danh sách booking của người dùng hiện tại
    @GetMapping("/bookings")
    public String listUserBookings(Model model, Principal principal) {
        if (principal == null) {
            return "redirect:/login";
        }
        
        Optional<User> userOpt = userService.findUserByUsername(principal.getName());
        
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            model.addAttribute("bookings", bookingService.findBookingsByUser(user));
        } else {
            model.addAttribute("bookings", java.util.Collections.emptyList());
        }
        
        return "default/user-bookings";
    }
    
    // Hủy booking
    @PostMapping("/booking/cancel/{id}")
    public String cancelBooking(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        Optional<Booking> bookingOpt = bookingService.findBookingById(id);
        
        if (!bookingOpt.isPresent()) {
            redirectAttributes.addFlashAttribute("error", "Không tìm thấy thông tin đặt tour");
            return "redirect:/bookings";
        }
        
        Booking booking = bookingOpt.get();
        
        // Chỉ có thể hủy nếu chưa thanh toán hoặc trạng thái là PENDING
        if (!"PENDING".equals(booking.getPaymentStatus())) {
            redirectAttributes.addFlashAttribute("error", "Không thể hủy tour đã thanh toán");
            return "redirect:/bookings";
        }
        
        bookingService.cancelBooking(id);
        redirectAttributes.addFlashAttribute("success", "Hủy đặt tour thành công");
        
        return "redirect:/bookings";
    }
} 