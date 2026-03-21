package com.springboot.dev_spring_boot_demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springboot.dev_spring_boot_demo.dao.TrekRepository;
import com.springboot.dev_spring_boot_demo.entity.Trek;

@Service
public class TrekService {

    private final TrekRepository trekRepository;

    @Autowired
    public TrekService(TrekRepository trekRepository) {
        this.trekRepository = trekRepository;
    }

    public List<Trek> findAllTreks() {
        return trekRepository.findAll();
    }

    public List<Trek> findAvailableTreks() {
        return trekRepository.findByAvailableTrue();
    }

    public Optional<Trek> findTrekById(Long id) {
        return trekRepository.findById(id);
    }

    public Trek saveTrek(Trek trek) {
        return trekRepository.save(trek);
    }

    public void deleteTrek(Long id) {
        trekRepository.deleteById(id);
    }

    public List<Trek> findTreksByDifficulty(String difficulty) {
        return trekRepository.findByDifficulty(difficulty);
    }

    public List<Trek> findTreksByLocation(String location) {
        return trekRepository.findByLocationContainingIgnoreCase(location);
    }

    public List<Trek> findTreksByMaxPrice(double maxPrice) {
        return trekRepository.findByPriceLessThanEqual(maxPrice);
    }

    public List<Trek> findTreksByMaxDuration(int days) {
        return trekRepository.findByDurationLessThanEqual(days);
    }
} 