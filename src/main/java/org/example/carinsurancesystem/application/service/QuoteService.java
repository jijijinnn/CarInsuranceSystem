package org.example.carinsurancesystem.application.service;

import org.example.carinsurancesystem.application.dto.QuoteRequest; // DTO import
import org.example.carinsurancesystem.application.dto.QuoteResponse; // DTO import
import org.example.carinsurancesystem.domain.entity.PremiumRate; // Entity import
import org.example.carinsurancesystem.domain.entity.InsuranceProduct;
import org.example.carinsurancesystem.domain.repository.InsuranceProductRepository;
import org.example.carinsurancesystem.domain.repository.PremiumRateRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;


@Service
@Transactional(readOnly = true)
public class QuoteService {

    private final PremiumRateRepository premiumRateRepository;
    private final InsuranceProductRepository insuranceProductRepository;
    private static final int MONTHS_IN_YEAR = 12;
    private static final BigDecimal UPGRADE_COST = new BigDecimal("3000");

    public QuoteService(PremiumRateRepository premiumRateRepository, InsuranceProductRepository  insuranceProductRepository) {
        this.premiumRateRepository = premiumRateRepository;
        this.insuranceProductRepository = insuranceProductRepository;
    }
    public List<QuoteResponse> compareQuotes(QuoteRequest request) {

        // DB에서 조건에 맞는 기본ss 데이터 조회 (PremiumRateRepository 사용)
        List<PremiumRate> rates = premiumRateRepository.findAllByAgeGroupAndCarType(
                request.getAgeGroup(),
                request.getCarType()
        );

        // 데이터가 없을 경우 처리
        if (rates.isEmpty()) {
            // 데이터가 없다면 빈 리스트 반환 (500 에러 방지)
            return Collections.emptyList();
        }

        return rates.stream().map(rate -> {
            InsuranceProduct product = insuranceProductRepository.findById(rate.getProductId()).orElse(null);


            BigDecimal finalPremium = rate.getBaseRate();

            if (request.isUpgradeSelected()){
                finalPremium = finalPremium.add(UPGRADE_COST);
            }

            if(request.getPaymentType()!= null && request.getPaymentType().equals("YEAR")){
                finalPremium = finalPremium.multiply(new BigDecimal(MONTHS_IN_YEAR));
            }

            QuoteResponse response = new QuoteResponse();
            response.setMonthlyPremium(finalPremium);


            if (product != null){
                response.setProductName("Product: " + rate.getProductId());
                response.setCompanyName("Company" + product.getCompanyName());
            }else {
                response.setProductName("상품명 누락");
                response.setCompanyName("없음");
            }
            return response;
        }).collect(Collectors.toList());

    }
}




