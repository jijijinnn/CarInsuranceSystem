package org.example.carinsurancesystem.application.service;

import org.example.carinsurancesystem.application.dto.QuoteRequest;
import org.example.carinsurancesystem.application.dto.QuoteResponse;
import org.example.carinsurancesystem.domain.entity.InsuranceProduct;
import org.example.carinsurancesystem.domain.entity.PremiumRate;
import org.example.carinsurancesystem.domain.entity.ProductCoverage;
import org.example.carinsurancesystem.domain.repository.InsuranceProductRepository;
import org.example.carinsurancesystem.domain.repository.PremiumRateRepository;
import org.example.carinsurancesystem.domain.repository.ProductCoverageRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class QuoteService {

    private static final BigDecimal MONTHS_IN_YEAR = new BigDecimal("12");
    private static final BigDecimal UPGRADE_COST = new BigDecimal("5000");

    private final PremiumRateRepository premiumRateRepository;
    private final InsuranceProductRepository insuranceProductRepository;
    //보장 내역 조회용 리포지토리
    private final ProductCoverageRepository productCoverageRepository;

    // 생성자
    public QuoteService(PremiumRateRepository premiumRateRepository,
                        InsuranceProductRepository insuranceProductRepository,
                        ProductCoverageRepository productCoverageRepository) {
        this.premiumRateRepository = premiumRateRepository;
        this.insuranceProductRepository = insuranceProductRepository;
        this.productCoverageRepository = productCoverageRepository;
    }

    //리스트 조회
    public List<QuoteResponse> compareQuotes(QuoteRequest request) {
        List<PremiumRate> rates = premiumRateRepository.findAllByAgeGroupAndCarType(
                request.getAgeGroup(),
                request.getCarType()
        );

        if (rates.isEmpty()) {
            return Collections.emptyList();
        }

        return rates.stream().map(rate -> {
            InsuranceProduct product = insuranceProductRepository.findById(rate.getProductId()).orElse(null);
            BigDecimal finalPremium = rate.getBaseRate();

            if (request.isUpgradeSelected()) {
                finalPremium = finalPremium.add(UPGRADE_COST);
            }
            if ("Yearly".equalsIgnoreCase(request.getPaymentType())) {
                finalPremium = finalPremium.multiply(MONTHS_IN_YEAR);
            }

            QuoteResponse response = new QuoteResponse();
            response.setMonthlyPremium(finalPremium);
            response.setProductId(rate.getProductId());

            if (product != null) {
                response.setProductName(product.getProductName());
                response.setCompanyName(product.getCompanyName());
                response.setMainCoverage(product.getMainCoverage());
            } else {
                response.setProductName("なし");
                response.setCompanyName("なし");
                response.setMainCoverage("基本補償");
            }
            return response;
        }).collect(Collectors.toList());
    }

    //보장 내역 단건 조회
    public ProductCoverage getCoverageDetail(String productId) {
        return productCoverageRepository.findById(productId).orElse(null);
    }
}