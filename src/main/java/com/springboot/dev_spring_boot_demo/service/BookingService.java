package com.springboot.dev_spring_boot_demo.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springboot.dev_spring_boot_demo.dao.BookingRepository;
import com.springboot.dev_spring_boot_demo.entity.Booking;
import com.springboot.dev_spring_boot_demo.entity.Trek;
import com.springboot.dev_spring_boot_demo.entity.User;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;

    @Autowired
    public BookingService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    public List<Booking> findAllBookings() {
        return bookingRepository.findAll();
    }

    public Optional<Booking> findBookingById(Long id) {
        return bookingRepository.findById(id);
    }

    public List<Booking> findBookingsByUser(User user) {
        return bookingRepository.findByUser(user);
    }

    public List<Booking> findBookingsByTrekId(Long trekId) {
        return bookingRepository.findByTrekId(trekId);
    }

    public List<Booking> findBookingsByPaymentStatus(String status) {
        return bookingRepository.findByPaymentStatus(status);
    }

    public Booking createBooking(User user, Trek trek, int numberOfParticipants) {
        Booking booking = new Booking();
        booking.setUser(user);
        booking.setTrek(trek);
        booking.setNumberOfParticipants(numberOfParticipants);
        booking.setAmount(trek.getPrice().multiply(BigDecimal.valueOf(numberOfParticipants)));
        booking.setBookingDate(LocalDateTime.now());
        booking.setPaymentStatus("PENDING");
        
        return bookingRepository.save(booking);
    }

    public Booking saveBooking(Booking booking) {
        return bookingRepository.save(booking);
    }

    public void deleteBooking(Long id) {
        bookingRepository.deleteById(id);
    }

    public Booking confirmPayment(Long bookingId, String transactionId) {
        Optional<Booking> optionalBooking = bookingRepository.findById(bookingId);
        if (optionalBooking.isPresent()) {
            Booking booking = optionalBooking.get();
            booking.setPaymentStatus("COMPLETED");
            booking.setPaymentDate(LocalDateTime.now());
            booking.setTransactionId(transactionId);
            return bookingRepository.save(booking);
        }
        return null;
    }

    public Booking cancelBooking(Long bookingId) {
        Optional<Booking> optionalBooking = bookingRepository.findById(bookingId);
        if (optionalBooking.isPresent()) {
            Booking booking = optionalBooking.get();
            booking.setPaymentStatus("CANCELLED");
            return bookingRepository.save(booking);
        }
        return null;
    }

    public List<Booking> findExpiredBookings() {
        return bookingRepository.findExpiredBookings();
    }
} 