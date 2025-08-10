package com.example.demo.controller;

import com.example.demo.service.CafeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final CafeService cafeService;

    public HomeController(CafeService cafeService) {
        this.cafeService = cafeService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("cafes", cafeService.getAllCafes());
        return "index";
    }
}
