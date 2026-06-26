package com.northbridge.device.repository;

import com.northbridge.device.entity.DeviceProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface DeviceProfileRepository extends JpaRepository<DeviceProfile, Long> {
    Optional<DeviceProfile> findByDeviceId(String deviceId);
}
