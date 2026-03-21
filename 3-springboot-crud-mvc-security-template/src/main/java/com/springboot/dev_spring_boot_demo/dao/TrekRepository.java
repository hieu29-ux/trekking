package com.springboot.dev_spring_boot_demo.dao;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.springboot.dev_spring_boot_demo.entity.Trek;

@Repository
public interface TrekRepository extends JpaRepository<Trek, Long> {
    
    List<Trek> findByDateAfter(LocalDate date);
    
    List<Trek> findByDifficulty(String difficulty);
    
    List<Trek> findByLocationContaining(String location);
} 