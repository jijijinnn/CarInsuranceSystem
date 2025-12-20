package org.example.carinsurancesystem.application.dto;

import java.math.BigDecimal;

public class QuoteResponse {
    private String productName;
    private String companyName;
    private BigDecimal monthlyPremium;
    private String productId;

    private String mainCoverage;

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public BigDecimal getMonthlyPremium() { return monthlyPremium; }
    public void setMonthlyPremium(BigDecimal monthlyPremium) { this.monthlyPremium = monthlyPremium; }

    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }

    // Getter/Setter 필수
    public String getMainCoverage() { return mainCoverage; }
    public void setMainCoverage(String mainCoverage) { this.mainCoverage = mainCoverage; }
}