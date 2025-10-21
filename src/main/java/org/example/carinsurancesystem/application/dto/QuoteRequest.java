package org.example.carinsurancesystem.application.dto;

public class QuoteRequest {
    // 검색 조건: 나이대 (20, 30, 40)
    private Integer ageGroup;

    // 검색 조건: 차종 (例: '軽自動車', '普通車')
    private String carType;

    //월지불, 연지불
    private String paymentType;
    // 추가 플랜 선택
    private boolean upgradeSelected; // 추가 플랜 선택

    public Integer getAgeGroup() {
        return ageGroup;
    }

    public void setAgeGroup(Integer ageGroup) {
        this.ageGroup = ageGroup;
    }

    public String getCarType() {
        return carType;
    }

    public void setCarType(String carType) {
        this.carType = carType;
    }

    public boolean isUpgradeSelected() {
        return upgradeSelected;
    }

    public void setUpgradeSelected(boolean upgradeSelected) {
        this.upgradeSelected = upgradeSelected;
    }

    public String getPaymentType() {
        return paymentType;
    }

    public void setPaymentType(String paymentType) {
        this.paymentType = paymentType;
    }
}