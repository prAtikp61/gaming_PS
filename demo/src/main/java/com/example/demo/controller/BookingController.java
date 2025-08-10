package com.example.demo.controller;

import com.example.demo.model.Booking;
import com.example.demo.model.Device;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.BookingService;
import com.example.demo.service.DeviceService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.time.LocalDateTime;

@Controller
@RequestMapping("/booking")
public class BookingController {

    private final BookingService bookingService;
    private final DeviceService deviceService;
    private final UserRepository userRepository;

    public BookingController(BookingService bookingService, DeviceService deviceService, UserRepository userRepository) {
        this.bookingService = bookingService;
        this.deviceService = deviceService;
        this.userRepository = userRepository;
    }

    @GetMapping("/new/{deviceId}")
    public String bookingForm(@PathVariable("deviceId") Long deviceId, Model model) {
        Device device = deviceService.getDeviceById(deviceId).orElseThrow();
        model.addAttribute("device", device);
        model.addAttribute("booking", new Booking());
        return "booking-form";
    }

    @PostMapping("/new/{deviceId}")
    public String createBooking(@PathVariable("deviceId") Long deviceId,
                                @RequestParam("duration") int durationInMinutes,
                                @AuthenticationPrincipal UserDetails userDetails,
                                Model model) {
        try {
            User user = userRepository.findByUsername(userDetails.getUsername()).orElseThrow();
            Device device = deviceService.getDeviceById(deviceId).orElseThrow();
            LocalDateTime startTime = LocalDateTime.now();
            LocalDateTime endTime = startTime.plusMinutes(durationInMinutes);

            Booking booking = bookingService.createBooking(user, device, startTime, endTime);
            model.addAttribute("booking", booking);
            return "booking-confirmation";
        } catch (IOException e) {
            // Handle error
            return "redirect:/error";
        }
    }
}
