package org.example.carinsurancesystem.domain.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Lob; // CLOB 사용을 위한 어노테이션

@Entity
@Table(name = "TB_INSURANCE_PROD") // 실제 DB 테이블 이름과 매핑
public class InsuranceProduct {

    // 1. PRODUCT_ID (VARCHAR2(50) PRIMARY KEY)
    @Id
    @Column(name = "PRODUCT_ID", length = 50)
    private String productId;

    // 2. COMPANY_NAME (VARCHAR2(100) NOT NULL)
    @Column(name = "COMPANY_NAME", length = 100, nullable = false)
    private String companyName;

    // 3. PRODUCT_NAME (VARCHAR2(100) NOT NULL)
    @Column(name = "PRODUCT_NAME", length = 100, nullable = false)
    private String productName;

    // 4. MAIN_COVERAGE (CLOB)
    @Lob // CLOB, BLOB 등 대용량 데이터 타입에 사용
    @Column(name = "MAIN_COVERAGE")
    private String mainCoverage; // Java에서는 String으로 매핑

    // 5. PAYMENT_METHOD (VARCHAR2(50))
    @Column(name = "PAYMENT_METHOD", length = 50)
    private String paymentMethod;
    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getMainCoverage() {
        return mainCoverage;
    }

    public void setMainCoverage(String mainCoverage) {
        this.mainCoverage = mainCoverage;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }



}