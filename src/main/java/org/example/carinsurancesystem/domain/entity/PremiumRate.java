package org.example.carinsurancesystem.domain.entity;

import jakarta.persistence.*;
import java.math.BigDecimal; // 가격 계산을 위해 정밀한 BigDecimal 사용 권장

@Entity
@Table(name = "TB_PREMIUM_RATES")
public class PremiumRate {

    // 1. RATE_ID (NUMBER PRIMARY KEY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Oracle에서 적절한 생성 전략 선택 필요
    @Column(name = "RATE_ID")
    private Long rateId;

    // 2. PRODUCT_ID (VARCHAR2(50) NOT NULL) - 외래키지만 JPA에서는 필드로만 정의
    @Column(name = "PRODUCT_ID", length = 50, nullable = false)
    private String productId;

    // 3. AGE_GROUP (NUMBER(2) NOT NULL)
    @Column(name = "AGE_GROUP", nullable = false)
    private Integer ageGroup;

    // 4. CAR_TYPE (VARCHAR2(50) NOT NULL)
    @Column(name = "CAR_TYPE", length = 50, nullable = false)
    private String carType;

    // 5. BASE_RATE (NUMBER(10, 2) NOT NULL)
    @Column(name = "BASE_RATE", precision = 10, scale = 2, nullable = false)
    private BigDecimal baseRate; // 돈 관련은 BigDecimal 사용 권장

    public Long getRateId() {
        return rateId;
    }

    public void setRateId(Long rateId) {
        this.rateId = rateId;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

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

    public BigDecimal getBaseRate() {
        return baseRate;
    }

    public void setBaseRate(BigDecimal baseRate) {
        this.baseRate = baseRate;
    }
}