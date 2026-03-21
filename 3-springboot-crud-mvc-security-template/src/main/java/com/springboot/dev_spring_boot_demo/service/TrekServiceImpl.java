package com.springboot.dev_spring_boot_demo.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springboot.dev_spring_boot_demo.dao.TrekRepository;
import com.springboot.dev_spring_boot_demo.entity.Trek;

@Service
public class TrekServiceImpl implements TrekService {

    private final TrekRepository trekRepository;

    @Autowired
    public TrekServiceImpl(TrekRepository trekRepository) {
        this.trekRepository = trekRepository;
    }

    @Override
    public List<Trek> findAll() {
        return trekRepository.findAll();
    }

    @Override
    public Trek findById(Long id) {
        Optional<Trek> result = trekRepository.findById(id);
        Trek trek = null;

        if (result.isPresent()) {
            trek = result.get();
        } else {
            throw new RuntimeException("Không tìm thấy chuyến đi có ID - " + id);
        }

        return trek;
    }

    @Override
    public void save(Trek trek) {
        trekRepository.save(trek);
    }

    @Override
    public void deleteById(Long id) {
        trekRepository.deleteById(id);
    }

    @Override
    public List<Trek> findUpcomingTreks() {
        LocalDate today = LocalDate.now();
        return trekRepository.findByDateAfter(today);
    }

    @Override
    public List<Trek> findByDifficulty(String difficulty) {
        return trekRepository.findByDifficulty(difficulty);
    }

    @Override
    public List<Trek> findByLocation(String location) {
        return trekRepository.findByLocationContaining(location);
    }
} 