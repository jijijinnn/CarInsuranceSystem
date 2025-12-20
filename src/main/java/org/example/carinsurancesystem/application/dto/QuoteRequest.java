package org.example.carinsurancesystem.application.dto;

public class QuoteRequest {
    private Integer ageGroup;
    private String carType;
    private String paymentType;     // "Monthly" or "Yearly"
    private boolean upgradeSelected; // true or false

    // Getter & Setter
    public Integer getAgeGroup() { return ageGroup; }
    public void setAgeGroup(Integer ageGroup) { this.ageGroup = ageGroup; }

    public String getCarType() { return carType; }
    public void setCarType(String carType) { this.carType = carType; }

    public String getPaymentType() { return paymentType; }
    public void setPaymentType(String paymentType) { this.paymentType = paymentType; }

    public boolean isUpgradeSelected() { return upgradeSelected; }
    public void setUpgradeSelected(boolean upgradeSelected) { this.upgradeSelected = upgradeSelected; }
}