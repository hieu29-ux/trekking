package com.springboot.dev_spring_boot_demo.controller;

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
import com.springboot.dev_spring_boot_demo.service.BookingService;
import com.springboot.dev_spring_boot_demo.service.TrekService;
import com.springboot.dev_spring_boot_demo.service.UserService;

@Controller
@RequestMapping("/admin/bookings")
public class AdminBookingController {

    private final BookingService bookingService;
    private final TrekService trekService;
    private final UserService userService;

    @Autowired
    public AdminBookingController(BookingService bookingService, TrekService trekService, UserService userService) {
        this.bookingService = bookingService;
        this.trekService = trekService;
        this.userService = userService;
    }

    @GetMapping({"", "/"})
    public String listAllBookings(Model model) {
        model.addAttribute("bookings", bookingService.findAll());
        model.addAttribute("pendingCount", bookingService.findByPaymentStatus("PENDING").size());
        model.addAttribute("completedCount", bookingService.findByPaymentStatus("COMPLETED").size());
        model.addAttribute("cancelledCount", bookingService.findByPaymentStatus("CANCELLED").size());
        return "admin/bookings";
    }

    @GetMapping("/status/{status}")
    public String listBookingsByStatus(@PathVariable String status, Model model) {
        model.addAttribute("bookings", bookingService.findByPaymentStatus(status.toUpperCase()));
        model.addAttribute("currentStatus", status.toUpperCase());
        model.addAttribute("pendingCount", bookingService.findByPaymentStatus("PENDING").size());
        model.addAttribute("completedCount", bookingService.findByPaymentStatus("COMPLETED").size());
        model.addAttribute("cancelledCount", bookingService.findByPaymentStatus("CANCELLED").size());
        return "admin/bookings";
    }

    @GetMapping("/detail/{id}")
    public String showBookingDetail(@PathVariable Long id, Model model) {
        try {
            Booking booking = bookingService.findById(id);
            model.addAttribute("booking", booking);
            return "admin/booking-detail";
        } catch (RuntimeException e) {
            return "redirect:/admin/bookings";
        }
    }

    @PostMapping("/update-status")
    public String updateBookingStatus(
            @RequestParam Long bookingId,
            @RequestParam String status,
            RedirectAttributes redirectAttributes) {
        
        try {
            Booking booking = bookingService.findById(bookingId);
            
            if ("COMPLETED".equals(status)) {
                bookingService.completePayment(bookingId, "ADMIN-" + System.currentTimeMillis());
                redirectAttributes.addFlashAttribute("success", "Cập nhật trạng thái đặt vé thành COMPLETED thành công");
            } else if ("CANCELLED".equals(status)) {
                bookingService.cancelBooking(bookingId);
                redirectAttributes.addFlashAttribute("success", "Cập nhật trạng thái đặt vé thành CANCELLED thành công");
            } else {
                booking.setPaymentStatus(status);
                bookingService.save(booking);
                redirectAttributes.addFlashAttribute("success", "Cập nhật trạng thái đặt vé thành " + status + " thành công");
            }
            
            return "redirect:/admin/bookings/detail/" + bookingId;
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", "Có lỗi xảy ra khi cập nhật trạng thái: " + e.getMessage());
            return "redirect:/admin/bookings";
        }
    }

    @GetMapping("/delete/{id}")
    public String deleteBooking(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            bookingService.deleteById(id);
            redirectAttributes.addFlashAttribute("success", "Xóa đặt vé thành công");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", "Có lỗi xảy ra khi xóa đặt vé: " + e.getMessage());
        }
        return "redirect:/admin/bookings";
    }
} 