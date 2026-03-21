package com.springboot.dev_spring_boot_demo.service;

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
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;

    @Autowired
    public BookingServiceImpl(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    @Override
    public List<Booking> findAll() {
        return bookingRepository.findAll();
    }

    @Override
    public Booking findById(Long id) {
        Optional<Booking> result = bookingRepository.findById(id);
        Booking booking = null;

        if (result.isPresent()) {
            booking = result.get();
        } else {
            throw new RuntimeException("Không tìm thấy đơn đặt vé có ID - " + id);
        }

        return booking;
    }

    @Override
    public Booking save(Booking booking) {
        return bookingRepository.save(booking);
    }

    @Override
    public void deleteById(Long id) {
        bookingRepository.deleteById(id);
    }

    @Override
    public List<Booking> findByUser(User user) {
        return bookingRepository.findByUser(user);
    }

    @Override
    public List<Booking> findByTrek(Trek trek) {
        return bookingRepository.findByTrek(trek);
    }

    @Override
    public List<Booking> findByPaymentStatus(String paymentStatus) {
        return bookingRepository.findByPaymentStatus(paymentStatus);
    }

    @Override
    public Booking createBooking(User user, Trek trek, Double amount) {
        Booking booking = new Booking(user, trek, "PENDING", amount);
        booking.setBookingDate(LocalDateTime.now());
        return bookingRepository.save(booking);
    }

    @Override
    public Booking completePayment(Long bookingId, String transactionId) {
        Booking booking = findById(bookingId);
        booking.setPaymentStatus("COMPLETED");
        booking.setPaymentDate(LocalDateTime.now());
        booking.setTransactionId(transactionId);
        return bookingRepository.save(booking);
    }

    @Override
    public Booking cancelBooking(Long bookingId) {
        Booking booking = findById(bookingId);
        booking.setPaymentStatus("CANCELLED");
        return bookingRepository.save(booking);
    }
} 