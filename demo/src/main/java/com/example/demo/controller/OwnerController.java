package com.example.demo.controller;

import com.example.demo.model.Cafe;
import com.example.demo.model.Device;
import com.example.demo.model.User;
import com.example.demo.service.CafeService;
import com.example.demo.service.DeviceService;
import com.example.demo.service.QrCodeService;
import com.example.demo.service.UserService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.example.demo.repository.UserRepository;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;


@Controller
@RequestMapping("/owner")
public class OwnerController {

    private final CafeService cafeService;
    private final DeviceService deviceService;
    private final QrCodeService qrCodeService;
    private final UserRepository userRepository;

    public OwnerController(CafeService cafeService, DeviceService deviceService, QrCodeService qrCodeService, UserRepository userRepository) {
        this.cafeService = cafeService;
        this.deviceService = deviceService;
        this.qrCodeService = qrCodeService;
        this.userRepository = userRepository;
    }

    @GetMapping("/dashboard")
    public String ownerDashboard(Model model, @AuthenticationPrincipal UserDetails userDetails) {
        User owner = userRepository.findByUsername(userDetails.getUsername()).orElseThrow();
        model.addAttribute("cafes", cafeService.getCafesByOwner(owner));
        return "owner/dashboard";
    }

    @GetMapping("/cafes/new")
    public String newCafeForm(Model model) {
        model.addAttribute("cafe", new Cafe());
        return "owner/cafe-form";
    }

    @PostMapping("/cafes/new")
    public String createCafe(@ModelAttribute("cafe") Cafe cafe, @AuthenticationPrincipal UserDetails userDetails) {
        User owner = userRepository.findByUsername(userDetails.getUsername()).orElseThrow();
        cafeService.createCafe(cafe, owner);
        return "redirect:/owner/dashboard";
    }

    @GetMapping("/cafes/{id}")
    public String cafeDetails(@PathVariable("id") Long id, Model model) {
        model.addAttribute("cafe", cafeService.getCafeById(id).orElseThrow());
        return "owner/cafe-details";
    }

    @GetMapping("/cafes/{cafeId}/devices/new")
    public String newDeviceForm(@PathVariable("cafeId") Long cafeId, Model model) {
        model.addAttribute("device", new Device());
        model.addAttribute("cafeId", cafeId);
        return "owner/device-form";
    }

    @PostMapping("/cafes/{cafeId}/devices/new")
    public String createDevice(@PathVariable("cafeId") Long cafeId, @ModelAttribute("device") Device device) {
        Cafe cafe = cafeService.getCafeById(cafeId).orElseThrow();
        deviceService.addDevice(device, cafe);
        return "redirect:/owner/cafes/" + cafeId;
    }

    @GetMapping("/cafes/{cafeId}/devices/{deviceId}/edit")
    public String editDeviceForm(@PathVariable("cafeId") Long cafeId, @PathVariable("deviceId") Long deviceId, Model model) {
        model.addAttribute("device", deviceService.getDeviceById(deviceId).orElseThrow());
        model.addAttribute("cafeId", cafeId);
        return "owner/device-form";
    }

    @PostMapping("/cafes/{cafeId}/devices/{deviceId}/edit")
    public String updateDevice(@PathVariable("cafeId") Long cafeId, @PathVariable("deviceId") Long deviceId, @ModelAttribute("device") Device device) {
        device.setId(deviceId);
        Cafe cafe = cafeService.getCafeById(cafeId).orElseThrow();
        device.setCafe(cafe);
        deviceService.updateDevice(device);
        return "redirect:/owner/cafes/" + cafeId;
    }

    @GetMapping("/cafes/{cafeId}/devices/{deviceId}/delete")
    public String deleteDevice(@PathVariable("cafeId") Long cafeId, @PathVariable("deviceId") Long deviceId) {
        deviceService.deleteDevice(deviceId);
        return "redirect:/owner/cafes/" + cafeId;
    }

    @GetMapping("/verify-qr")
    public String verifyQrCodePage() {
        return "owner/verify-qr";
    }

    @PostMapping("/verify-qr")
    public String handleQrCodeUpload(@RequestParam("qrCodeFile") MultipartFile qrCodeFile, Model model) {
        if (qrCodeFile.isEmpty()) {
            model.addAttribute("error", "Please select a file to upload.");
            return "owner/verify-qr";
        }

        try {
            String decodedText = qrCodeService.decodeQrCode(qrCodeFile.getInputStream());
            model.addAttribute("decodedText", decodedText);
        } catch (IOException e) {
            model.addAttribute("error", "Could not decode QR code. Make sure it's a valid QR code image.");
        }

        return "owner/verify-qr";
    }
}
