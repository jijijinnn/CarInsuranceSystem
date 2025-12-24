package org.example.carinsurancesystem.application.controller;

import org.example.carinsurancesystem.application.dto.QuoteRequest;
import org.example.carinsurancesystem.application.dto.QuoteResponse;
import org.example.carinsurancesystem.application.service.QuoteService;
import org.example.carinsurancesystem.domain.entity.ProductCoverage;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/quotes")
public class QuoteController {

    private final QuoteService quoteService;

    public QuoteController(QuoteService quoteService) {
        this.quoteService = quoteService;
    }

    //견적 비교
    @PostMapping("/compare")
    public List<QuoteResponse> compare(@RequestBody QuoteRequest request) {
        return quoteService.compareQuotes(request);
    }
    //보장 내역 조회
    @GetMapping("/detail/{productId}")
    public ProductCoverage getDetail(@PathVariable String productId) {
        return quoteService.getCoverageDetail(productId);
    }
    //검토 리시트
    @GetMapping("/review_list.html")
    public String viewReviewList() {
        return "review_list";
    }
}