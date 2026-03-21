package com.springboot.dev_spring_boot_demo.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.springboot.dev_spring_boot_demo.entity.Booking;
import com.springboot.dev_spring_boot_demo.entity.User;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    
    List<Booking> findByUser(User user);
    
    List<Booking> findByTrekId(Long trekId);
    
    List<Booking> findByPaymentStatus(String status);
    
    @Query("SELECT b FROM Booking b WHERE b.paymentStatus = 'PENDING' AND b.bookingDate <= CURRENT_TIMESTAMP - 1")
    List<Booking> findExpiredBookings();
} 