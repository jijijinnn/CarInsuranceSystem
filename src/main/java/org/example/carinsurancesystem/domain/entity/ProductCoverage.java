package org.example.carinsurancesystem.domain.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "TB_PRODUCT_COVERAGE")
public class ProductCoverage {

    // 1. PRODUCT_ID (VARCHAR2(50) PRIMARY KEY) - 외래키 역할도 겸함
    @Id
    @Column(name = "PRODUCT_ID", length = 50)
    private String productId;

    // 2. PERSONAL_LIABILITY (VARCHAR2(100))
    @Column(name = "PERSONAL_LIABILITY", length = 100)
    private String personalLiability;

    // 3. DAILY_HOSPITAL_BENEFIT (VARCHAR2(100))
    @Column(name = "DAILY_HOSPITAL_BENEFIT", length = 100)
    private String dailyHospitalBenefit;

    // 4. DAILY_OUTPATIENT_BENEFIT (VARCHAR2(100))
    @Column(name = "DAILY_OUTPATIENT_BENEFIT", length = 100)
    private String dailyOutpatientBenefit;

    // 5. DEATH_DISABILITY (VARCHAR2(100))
    @Column(name = "DEATH_DISABILITY", length = 100)
    private String deathDisability;

    // 6. SURGERY_BENEFIT (VARCHAR2(100))
    @Column(name = "SURGERY_BENEFIT", length = 100)
    private String surgeryBenefit;

    // 7. LUMP_SUM_HOSPITAL (VARCHAR2(100))
    @Column(name = "LUMP_SUM_HOSPITAL", length = 100)
    private String lumpSumHospital;

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getPersonalLiability() {
        return personalLiability;
    }

    public void setPersonalLiability(String personalLiability) {
        this.personalLiability = personalLiability;
    }

    public String getDailyHospitalBenefit() {
        return dailyHospitalBenefit;
    }

    public void setDailyHospitalBenefit(String dailyHospitalBenefit) {
        this.dailyHospitalBenefit = dailyHospitalBenefit;
    }

    public String getDailyOutpatientBenefit() {
        return dailyOutpatientBenefit;
    }

    public void setDailyOutpatientBenefit(String dailyOutpatientBenefit) {
        this.dailyOutpatientBenefit = dailyOutpatientBenefit;
    }

    public String getDeathDisability() {
        return deathDisability;
    }

    public void setDeathDisability(String deathDisability) {
        this.deathDisability = deathDisability;
    }

    public String getSurgeryBenefit() {
        return surgeryBenefit;
    }

    public void setSurgeryBenefit(String surgeryBenefit) {
        this.surgeryBenefit = surgeryBenefit;
    }

    public String getLumpSumHospital() {
        return lumpSumHospital;
    }

    public void setLumpSumHospital(String lumpSumHospital) {
        this.lumpSumHospital = lumpSumHospital;
    }
}