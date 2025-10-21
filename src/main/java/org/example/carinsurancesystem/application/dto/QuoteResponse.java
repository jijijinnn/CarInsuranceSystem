package org.example.carinsurancesystem.application.dto;

import java.math.BigDecimal;
import java.util.List;

public class QuoteResponse {
    // 상품 이름
    private String productName;
    // 보험 회사 이름
    private String companyName;
    // 계산된 최종 월 보험료
    private BigDecimal monthlyPremium;

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public BigDecimal getMonthlyPremium() {
        return monthlyPremium;
    }

    public void setMonthlyPremium(BigDecimal monthlyPremium) {
        this.monthlyPremium = monthlyPremium;
    }
}