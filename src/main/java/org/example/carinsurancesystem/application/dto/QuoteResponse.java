package org.example.carinsurancesystem.application.dto;

import java.math.BigDecimal;

public class QuoteResponse {
    private String productId;
    private String productName;
    private String companyName;
    private BigDecimal monthlyPremium;
    private String mainCoverage; // 기존 요약 정보

    private String personalLiability;      // 대인배상
    private String dailyHospitalBenefit;   // 입원일당
    private String dailyOutpatientBenefit; // 통원일당
    private String surgeryBenefit;         // 수술비
    private String deathDisability;        // 사망/후유장해
    private String lawyerCost;             // 변호사 비용
    private String joinCondition;          // 가입조건
    private String applyType;              //신청 타입
    private String payment;                //지불 방법
    private String cancelFee;              // 취소비용

    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }
    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }
    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }
    public BigDecimal getMonthlyPremium() { return monthlyPremium; }
    public void setMonthlyPremium(BigDecimal monthlyPremium) { this.monthlyPremium = monthlyPremium; }
    public String getMainCoverage() { return mainCoverage; }
    public void setMainCoverage(String mainCoverage) { this.mainCoverage = mainCoverage; }

    public String getPersonalLiability() { return personalLiability; }
    public void setPersonalLiability(String personalLiability) { this.personalLiability = personalLiability; }
    public String getDailyHospitalBenefit() { return dailyHospitalBenefit; }
    public void setDailyHospitalBenefit(String dailyHospitalBenefit) { this.dailyHospitalBenefit = dailyHospitalBenefit; }
    public String getDailyOutpatientBenefit() { return dailyOutpatientBenefit; }
    public void setDailyOutpatientBenefit(String dailyOutpatientBenefit) { this.dailyOutpatientBenefit = dailyOutpatientBenefit; }
    public String getSurgeryBenefit() { return surgeryBenefit; }
    public void setSurgeryBenefit(String surgeryBenefit) { this.surgeryBenefit = surgeryBenefit; }
    public String getDeathDisability() { return deathDisability; }
    public void setDeathDisability(String deathDisability) { this.deathDisability = deathDisability; }
    public String getLawyerCost() { return lawyerCost; }
    public void setLawyerCost(String lawyerCost) { this.lawyerCost = lawyerCost; }
    public String getJoinCondition() { return joinCondition; }
    public void setJoinCondition(String joinCondition) { this.joinCondition = joinCondition; }
    public String getApplyType() { return applyType; }
    public void setApplyType(String applyType) { this.applyType = applyType; }
    public String getPayment() { return payment; }
    public void setPayment(String payment) { this.payment = payment; }
    public String getCancelFee() { return cancelFee; }
    public void setCancelFee(String cancelFee) { this.cancelFee = cancelFee; }

}