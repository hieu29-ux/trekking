package com.springboot.dev_spring_boot_demo.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.springboot.dev_spring_boot_demo.entity.Booking;
import com.springboot.dev_spring_boot_demo.entity.Trek;
import com.springboot.dev_spring_boot_demo.entity.User;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    
    List<Booking> findByUser(User user);
    
    List<Booking> findByTrek(Trek trek);
    
    List<Booking> findByPaymentStatus(String paymentStatus);
    
    List<Booking> findByUserAndPaymentStatus(User user, String paymentStatus);
    
    List<Booking> findByTrekAndPaymentStatus(Trek trek, String paymentStatus);
} 