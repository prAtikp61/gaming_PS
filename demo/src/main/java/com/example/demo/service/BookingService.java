package com.example.demo.service;

import com.example.demo.model.Booking;
import com.example.demo.model.Device;
import com.example.demo.model.User;

import java.io.IOException;
import java.time.LocalDateTime;

public interface BookingService {
    Booking createBooking(User user, Device device, LocalDateTime startTime, LocalDateTime endTime) throws IOException;
}
