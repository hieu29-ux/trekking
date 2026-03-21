package com.springboot.dev_spring_boot_demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.dev_spring_boot_demo.entity.Trek;
import com.springboot.dev_spring_boot_demo.service.TrekService;

@RestController
@RequestMapping("/api/treks")
public class TrekRestController {

    private final TrekService trekService;

    @Autowired
    public TrekRestController(TrekService trekService) {
        this.trekService = trekService;
    }

    // Lấy tất cả treks
    @GetMapping("")
    public List<Trek> getAllTreks() {
        return trekService.findAll();
    }

    // Lấy các treks sắp tới
    @GetMapping("/upcoming")
    public List<Trek> getUpcomingTreks() {
        return trekService.findUpcomingTreks();
    }

    // Lấy trek theo ID
    @GetMapping("/{id}")
    public ResponseEntity<Trek> getTrekById(@PathVariable Long id) {
        try {
            Trek trek = trekService.findById(id);
            return ResponseEntity.ok(trek);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Tìm trek theo độ khó
    @GetMapping("/difficulty/{difficulty}")
    public List<Trek> getTreksByDifficulty(@PathVariable String difficulty) {
        return trekService.findByDifficulty(difficulty);
    }

    // Tìm trek theo vị trí
    @GetMapping("/location/{location}")
    public List<Trek> getTreksByLocation(@PathVariable String location) {
        return trekService.findByLocation(location);
    }

    // Thêm trek mới
    @PostMapping("")
    public ResponseEntity<Trek> addTrek(@RequestBody Trek trek) {
        // Đặt ID là null để đảm bảo tạo mới
        trek.setId(null);
        trekService.save(trek);
        return ResponseEntity.status(HttpStatus.CREATED).body(trek);
    }

    // Cập nhật trek
    @PutMapping("/{id}")
    public ResponseEntity<Trek> updateTrek(@PathVariable Long id, @RequestBody Trek trek) {
        try {
            // Kiểm tra xem trek có tồn tại không
            Trek existingTrek = trekService.findById(id);
            
            // Đặt ID từ path variable
            trek.setId(id);
            trekService.save(trek);
            return ResponseEntity.ok(trek);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Xóa trek
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTrek(@PathVariable Long id) {
        try {
            // Kiểm tra xem trek có tồn tại không
            Trek existingTrek = trekService.findById(id);
            
            trekService.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
} 