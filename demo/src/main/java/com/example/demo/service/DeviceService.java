package com.example.demo.service;

import com.example.demo.model.Device;
import com.example.demo.model.Cafe;

import java.util.List;
import java.util.Optional;

public interface DeviceService {
    Device addDevice(Device device, Cafe cafe);
    Optional<Device> getDeviceById(Long id);
    List<Device> getDevicesByCafe(Cafe cafe);
    Device updateDevice(Device device);
    void deleteDevice(Long id);
}
