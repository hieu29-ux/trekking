package com.springboot.dev_spring_boot_demo.service;

import java.util.List;

import com.springboot.dev_spring_boot_demo.entity.Trek;

public interface TrekService {
    
    List<Trek> findAll();
    
    Trek findById(Long id);
    
    void save(Trek trek);
    
    void deleteById(Long id);
    
    List<Trek> findUpcomingTreks();
    
    List<Trek> findByDifficulty(String difficulty);
    
    List<Trek> findByLocation(String location);
} 