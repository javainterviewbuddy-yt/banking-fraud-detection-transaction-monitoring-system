package com.northbridge.device.controller;

import com.northbridge.device.dto.DeviceRiskResponse;
import com.northbridge.device.entity.DeviceProfile;
import com.northbridge.device.repository.DeviceProfileRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/devices")
public class DeviceController {
    private final DeviceProfileRepository repository;

    public DeviceController(DeviceProfileRepository repository) { this.repository = repository; }

    @PostMapping
    public DeviceProfile register(@RequestBody DeviceProfile deviceProfile) {
        deviceProfile.setLastLoginTime(LocalDateTime.now());
        return repository.save(deviceProfile);
    }

    @GetMapping("/{deviceId}/risk")
    public DeviceRiskResponse risk(@PathVariable String deviceId) {
        return repository.findByDeviceId(deviceId)
                .map(device -> new DeviceRiskResponse(device.getDeviceId(), true,
                        "BLACKLISTED".equalsIgnoreCase(device.getDeviceStatus()), device.getRiskLevel()))
                .orElseGet(() -> new DeviceRiskResponse(deviceId, false, false, "HIGH"));
    }

    @GetMapping
    public List<DeviceProfile> all() { return repository.findAll(); }
}
