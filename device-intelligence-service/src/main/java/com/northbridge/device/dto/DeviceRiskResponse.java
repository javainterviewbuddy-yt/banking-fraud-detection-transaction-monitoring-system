package com.northbridge.device.dto;

public class DeviceRiskResponse {
    private String deviceId;
    private boolean knownDevice;
    private boolean blacklisted;
    private String riskLevel;

    public DeviceRiskResponse(String deviceId, boolean knownDevice, boolean blacklisted, String riskLevel) {
        this.deviceId = deviceId;
        this.knownDevice = knownDevice;
        this.blacklisted = blacklisted;
        this.riskLevel = riskLevel;
    }
    public String getDeviceId() { return deviceId; }
    public boolean isKnownDevice() { return knownDevice; }
    public boolean isBlacklisted() { return blacklisted; }
    public String getRiskLevel() { return riskLevel; }
}
