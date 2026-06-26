package com.northbridge.ingestion.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public class TransactionEventRequest {
    @NotBlank
    private String transactionId;
    @NotBlank
    private String customerId;
    private String accountNumber;
    @NotNull
    private BigDecimal amount;
    private String currency;
    private String channel;
    private String beneficiaryAccount;
    private boolean newBeneficiary;
    private String deviceId;
    private boolean newDevice;
    private boolean blacklistedDevice;
    private String ipAddress;
    private String location;
    private String homeCountry;
    private String customerRiskCategory;

    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }
    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }
    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }
    public String getChannel() { return channel; }
    public void setChannel(String channel) { this.channel = channel; }
    public String getBeneficiaryAccount() { return beneficiaryAccount; }
    public void setBeneficiaryAccount(String beneficiaryAccount) { this.beneficiaryAccount = beneficiaryAccount; }
    public boolean isNewBeneficiary() { return newBeneficiary; }
    public void setNewBeneficiary(boolean newBeneficiary) { this.newBeneficiary = newBeneficiary; }
    public String getDeviceId() { return deviceId; }
    public void setDeviceId(String deviceId) { this.deviceId = deviceId; }
    public boolean isNewDevice() { return newDevice; }
    public void setNewDevice(boolean newDevice) { this.newDevice = newDevice; }
    public boolean isBlacklistedDevice() { return blacklistedDevice; }
    public void setBlacklistedDevice(boolean blacklistedDevice) { this.blacklistedDevice = blacklistedDevice; }
    public String getIpAddress() { return ipAddress; }
    public void setIpAddress(String ipAddress) { this.ipAddress = ipAddress; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public String getHomeCountry() { return homeCountry; }
    public void setHomeCountry(String homeCountry) { this.homeCountry = homeCountry; }
    public String getCustomerRiskCategory() { return customerRiskCategory; }
    public void setCustomerRiskCategory(String customerRiskCategory) { this.customerRiskCategory = customerRiskCategory; }
}
