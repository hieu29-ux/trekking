package com.springboot.dev_spring_boot_demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.springboot.dev_spring_boot_demo.service.TrekService;

@Controller
@RequestMapping("/")
public class HomeController {

    private final TrekService trekService;

    @Autowired
    public HomeController(TrekService trekService) {
        this.trekService = trekService;
    }

    @GetMapping({"", "/", "/index"})
    public String home(Model model) {
        // Lấy 3 chuyến đi sắp tới
        model.addAttribute("upcomingTreks", trekService.findUpcomingTreks());
        return "default/index";
    }

    @GetMapping("/upcoming-treks")
    public String upcomingTreks(Model model) {
        model.addAttribute("treks", trekService.findUpcomingTreks());
        return "default/upcoming-treks";
    }

    @GetMapping("/trek/{id}")
    public String trekDetail(@PathVariable Long id, Model model) {
        try {
            model.addAttribute("trek", trekService.findById(id));
            return "default/trek-detail";
        } catch (RuntimeException e) {
            return "redirect:/upcoming-treks";
        }
    }

    @GetMapping("/about")
    public String about() {
        return "default/about";
    }

    @GetMapping("/api-docs")
    public String apiDocs() {
        return "forward:/api-docs.html";
    }
}