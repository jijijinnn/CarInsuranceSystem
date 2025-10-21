package org.example.carinsurancesystem.application.controller;

import org.example.carinsurancesystem.application.dto.QuoteRequest;
import org.example.carinsurancesystem.application.dto.QuoteResponse;
import org.example.carinsurancesystem.application.service.QuoteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/quotes") // 기본 URL 설정
public class QuoteController {

    private final QuoteService quoteService;

    public QuoteController(QuoteService quoteService) {
        this.quoteService = quoteService;
    }

    @PostMapping("/compare")
    public ResponseEntity<List<QuoteResponse>> compareQuotes(@RequestBody QuoteRequest request) {

        List<QuoteResponse> responseList = quoteService.compareQuotes(request);

        return ResponseEntity.ok(responseList);
    }
}