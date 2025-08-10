package com.example.demo.service;

import com.example.demo.model.Cafe;
import com.example.demo.model.Device;
import com.example.demo.repository.DeviceRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class DeviceServiceImpl implements DeviceService {

    private final DeviceRepository deviceRepository;

    public DeviceServiceImpl(DeviceRepository deviceRepository) {
        this.deviceRepository = deviceRepository;
    }

    @Override
    public Device addDevice(Device device, Cafe cafe) {
        device.setCafe(cafe);
        return deviceRepository.save(device);
    }

    @Override
    public Optional<Device> getDeviceById(Long id) {
        return deviceRepository.findById(id);
    }

    @Override
    public List<Device> getDevicesByCafe(Cafe cafe) {
        return deviceRepository.findAll().stream()
                .filter(device -> device.getCafe().getId().equals(cafe.getId()))
                .collect(Collectors.toList());
    }

    @Override
    public Device updateDevice(Device device) {
        return deviceRepository.save(device);
    }

    @Override
    public void deleteDevice(Long id) {
        deviceRepository.deleteById(id);
    }
}
