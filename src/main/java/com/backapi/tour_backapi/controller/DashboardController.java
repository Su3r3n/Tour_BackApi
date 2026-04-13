package com.backapi.tour_backapi.controller;

import com.backapi.tour_backapi.dto.AiQueryRequest;
import com.backapi.tour_backapi.dto.AiQueryResponse;
import com.backapi.tour_backapi.service.IntelligenceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final IntelligenceService intelligenceService;

    @PostMapping("/ask-ai")
    public ResponseEntity<AiQueryResponse> askAnalyticsAi(@RequestBody AiQueryRequest request) {
        return ResponseEntity.ok(intelligenceService.processStateOfficialQuery(request));
    }
}