package com.example.demo.service;

import com.example.demo.model.Booking;
import com.example.demo.model.Device;
import com.example.demo.model.DeviceStatus;
import com.example.demo.model.User;
import com.example.demo.repository.BookingRepository;
import com.example.demo.repository.DeviceRepository;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;
    private final DeviceRepository deviceRepository;
    private final QrCodeService qrCodeService;

    public BookingServiceImpl(BookingRepository bookingRepository, DeviceRepository deviceRepository, QrCodeService qrCodeService) {
        this.bookingRepository = bookingRepository;
        this.deviceRepository = deviceRepository;
        this.qrCodeService = qrCodeService;
    }

    @Override
    public Booking createBooking(User user, Device device, LocalDateTime startTime, LocalDateTime endTime) throws IOException {
        // 1. Update device status
        device.setStatus(DeviceStatus.IN_USE);
        deviceRepository.save(device);

        // 2. Create and save booking object to get an ID
        Booking booking = new Booking();
        booking.setUser(user);
        booking.setDevice(device);
        booking.setStartTime(startTime);
        booking.setEndTime(endTime);
        Booking savedBooking = bookingRepository.save(booking);


        // 3. Generate and save QR code
        String qrCodeText = "Booking ID: " + savedBooking.getId() + "\n" +
                            "User: " + user.getUsername() + "\n" +
                            "Device: " + device.getName() + " at " + device.getCafe().getName() + "\n" +
                            "Start: " + startTime + "\n" +
                            "End: " + endTime;

        byte[] qrCodeImage = qrCodeService.generateQrCode(qrCodeText, 250, 250);
        String qrCodeFileName = "qr-" + savedBooking.getId() + ".png";
        Path qrCodeDirPath = Paths.get("src/main/resources/static/qrcodes");
        if (!Files.exists(qrCodeDirPath)) {
            Files.createDirectories(qrCodeDirPath);
        }
        Path qrCodePath = qrCodeDirPath.resolve(qrCodeFileName);
        Files.write(qrCodePath, qrCodeImage);

        savedBooking.setQrCodePath("/qrcodes/" + qrCodeFileName);

        // 4. Update booking with QR code path
        return bookingRepository.save(savedBooking);
    }
}
