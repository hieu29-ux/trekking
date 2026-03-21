package com.springboot.dev_spring_boot_demo.service;

import java.util.List;

import com.springboot.dev_spring_boot_demo.entity.Booking;
import com.springboot.dev_spring_boot_demo.entity.Trek;
import com.springboot.dev_spring_boot_demo.entity.User;

public interface BookingService {

    List<Booking> findAll();
    
    Booking findById(Long id);
    
    Booking save(Booking booking);
    
    void deleteById(Long id);
    
    List<Booking> findByUser(User user);
    
    List<Booking> findByTrek(Trek trek);
    
    List<Booking> findByPaymentStatus(String paymentStatus);
    
    Booking createBooking(User user, Trek trek, Double amount);
    
    Booking completePayment(Long bookingId, String transactionId);
    
    Booking cancelBooking(Long bookingId);
} 