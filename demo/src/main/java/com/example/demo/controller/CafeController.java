package com.example.demo.controller;

import com.example.demo.service.CafeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/cafes")
public class CafeController {

    private final CafeService cafeService;

    public CafeController(CafeService cafeService) {
        this.cafeService = cafeService;
    }

    @GetMapping("/{id}")
    public String cafeDetails(@PathVariable("id") Long id, Model model) {
        model.addAttribute("cafe", cafeService.getCafeById(id).orElseThrow());
        return "cafe-details";
    }
}
