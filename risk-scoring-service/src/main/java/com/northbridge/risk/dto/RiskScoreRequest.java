package com.northbridge.risk.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public class RiskScoreRequest {
    @NotBlank
    private String transactionId;
    @NotBlank
    private String customerId;
    @NotNull
    private BigDecimal amount;
    private String currency;
    private String channel;
    private String location;
    private String homeCountry;
    private boolean newDevice;
    private boolean blacklistedDevice;
    private boolean newBeneficiary;
    private int velocityCount;
    private String customerRiskCategory;

    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }
    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }
    public String getChannel() { return channel; }
    public void setChannel(String channel) { this.channel = channel; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public String getHomeCountry() { return homeCountry; }
    public void setHomeCountry(String homeCountry) { this.homeCountry = homeCountry; }
    public boolean isNewDevice() { return newDevice; }
    public void setNewDevice(boolean newDevice) { this.newDevice = newDevice; }
    public boolean isBlacklistedDevice() { return blacklistedDevice; }
    public void setBlacklistedDevice(boolean blacklistedDevice) { this.blacklistedDevice = blacklistedDevice; }
    public boolean isNewBeneficiary() { return newBeneficiary; }
    public void setNewBeneficiary(boolean newBeneficiary) { this.newBeneficiary = newBeneficiary; }
    public int getVelocityCount() { return velocityCount; }
    public void setVelocityCount(int velocityCount) { this.velocityCount = velocityCount; }
    public String getCustomerRiskCategory() { return customerRiskCategory; }
    public void setCustomerRiskCategory(String customerRiskCategory) { this.customerRiskCategory = customerRiskCategory; }
}
