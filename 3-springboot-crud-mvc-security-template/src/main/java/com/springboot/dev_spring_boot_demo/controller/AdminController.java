package com.springboot.dev_spring_boot_demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.springboot.dev_spring_boot_demo.entity.Trek;
import com.springboot.dev_spring_boot_demo.service.TrekService;
import com.springboot.dev_spring_boot_demo.service.UserService;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final TrekService trekService;
    private final UserService userService;
    
    @Autowired
    public AdminController(TrekService trekService, UserService userService) {
        this.trekService = trekService;
        this.userService = userService;
    }

    @GetMapping({"", "/", "/dashboard"})
    public String dashboard(Model model) {
        model.addAttribute("treks", trekService.findAll());
        model.addAttribute("upcomingCount", trekService.findUpcomingTreks().size());
        model.addAttribute("userCount", userService.findAllUsers().size());
        return "admin/dashboard";
    }

    @GetMapping("/treks")
    public String listTreks(Model model) {
        model.addAttribute("treks", trekService.findAll());
        return "admin/treks";
    }

    @GetMapping("/treks/add")
    public String showFormForAdd(Model model) {
        Trek trek = new Trek();
        model.addAttribute("trek", trek);
        return "admin/trek-form";
    }

    @GetMapping("/treks/edit/{id}")
    public String showFormForUpdate(@PathVariable Long id, Model model) {
        try {
            model.addAttribute("trek", trekService.findById(id));
            return "admin/trek-form";
        } catch (RuntimeException e) {
            return "redirect:/admin/treks";
        }
    }

    @PostMapping("/treks/save")
    public String saveTrek(@ModelAttribute("trek") Trek trek) {
        trekService.save(trek);
        return "redirect:/admin/treks";
    }

    @GetMapping("/treks/delete/{id}")
    public String deleteTrek(@PathVariable Long id) {
        trekService.deleteById(id);
        return "redirect:/admin/treks";
    }
}