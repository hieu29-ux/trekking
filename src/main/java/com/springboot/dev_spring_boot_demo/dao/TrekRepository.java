package com.springboot.dev_spring_boot_demo.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.springboot.dev_spring_boot_demo.entity.Trek;

@Repository
public interface TrekRepository extends JpaRepository<Trek, Long> {
    
    List<Trek> findByAvailableTrue();
    
    List<Trek> findByDifficulty(String difficulty);
    
    List<Trek> findByLocationContainingIgnoreCase(String location);
    
    @Query("SELECT t FROM Trek t WHERE t.price <= :maxPrice")
    List<Trek> findByPriceLessThanEqual(double maxPrice);
    
    @Query("SELECT t FROM Trek t WHERE t.duration <= :days")
    List<Trek> findByDurationLessThanEqual(int days);
} 