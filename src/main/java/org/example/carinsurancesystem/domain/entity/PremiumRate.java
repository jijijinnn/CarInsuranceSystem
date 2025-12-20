package org.example.carinsurancesystem.domain.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "TB_PREMIUM_RATES")
public class PremiumRate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "RATE_ID")
    private Long rateId;

    @Column(name = "PRODUCT_ID", length = 50, nullable = false)
    private String productId;

    @Column(name = "AGE_GROUP", nullable = false)
    private Integer ageGroup;

    @Column(name = "CAR_TYPE", length = 50, nullable = false)
    private String carType;

    @Column(name = "BASE_RATE", precision = 10, scale = 2, nullable = false)
    private BigDecimal baseRate;

    public Long getRateId() { return rateId; }
    public void setRateId(Long rateId) { this.rateId = rateId; }

    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }

    public Integer getAgeGroup() { return ageGroup; }
    public void setAgeGroup(Integer ageGroup) { this.ageGroup = ageGroup; }

    public String getCarType() { return carType; }
    public void setCarType(String carType) { this.carType = carType; }

    public BigDecimal getBaseRate() { return baseRate; }
    public void setBaseRate(BigDecimal baseRate) { this.baseRate = baseRate; }
}