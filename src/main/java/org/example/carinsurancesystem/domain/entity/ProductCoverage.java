package org.example.carinsurancesystem.domain.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "TB_PRODUCT_COVERAGE")
public class ProductCoverage {

    @Id
    @Column(name = "PRODUCT_ID")
    private String productId;

    @Column(name = "PERSONAL_LIABILITY")
    private String personalLiability;      // 대인배상

    @Column(name = "DAILY_HOSPITAL_BENEFIT")
    private String dailyHospitalBenefit;   // 입원일당

    @Column(name = "DAILY_OUTPATIENT_BENEFIT")
    private String dailyOutpatientBenefit; // 통원일당

    @Column(name = "DEATH_DISABILITY")
    private String deathDisability;        // 사망/후유장해

    @Column(name = "SURGERY_BENEFIT")
    private String surgeryBenefit;         // 수술비

    @Column(name = "LUMP_SUM_HOSPITAL")
    private String lumpSumHospital;        // 입원일시금

    @Column(name = "LAWYER_COST")
    private String lawyerCost; // 변호사 비용

    @Column(name = "JOIN_CONDITION")
    private String joinCondition; // 가입 조건

    @Column(name = "APPLY_TYPE")
    private String applyType; // 신청 타입

    @Column(name = "PAYMENT")
    private String payment; // 지불방법

    @Column(name = "CANCEL_FEE")
    private String cancelFee; //취소 비용
    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }

    public String getPersonalLiability() { return personalLiability; }
    public void setPersonalLiability(String personalLiability) { this.personalLiability = personalLiability; }

    public String getDailyHospitalBenefit() { return dailyHospitalBenefit; }
    public void setDailyHospitalBenefit(String dailyHospitalBenefit) { this.dailyHospitalBenefit = dailyHospitalBenefit; }

    public String getDailyOutpatientBenefit() { return dailyOutpatientBenefit; }
    public void setDailyOutpatientBenefit(String dailyOutpatientBenefit) { this.dailyOutpatientBenefit = dailyOutpatientBenefit; }

    public String getDeathDisability() { return deathDisability; }
    public void setDeathDisability(String deathDisability) { this.deathDisability = deathDisability; }

    public String getSurgeryBenefit() { return surgeryBenefit; }
    public void setSurgeryBenefit(String surgeryBenefit) { this.surgeryBenefit = surgeryBenefit; }

    public String getLumpSumHospital() { return lumpSumHospital; }
    public void setLumpSumHospital(String lumpSumHospital) { this.lumpSumHospital = lumpSumHospital; }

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