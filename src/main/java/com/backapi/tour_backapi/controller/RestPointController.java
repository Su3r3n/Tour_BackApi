package com.backapi.tour_backapi.controller;

import com.backapi.tour_backapi.dto.RestPointPurchaseRequest;
import com.backapi.tour_backapi.dto.RestPointPurchaseResponse;
import com.backapi.tour_backapi.service.RestPointService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/rest-point")
@RequiredArgsConstructor
public class RestPointController {

    private final RestPointService restPointService;

    @PostMapping("/purchase")
    public ResponseEntity<RestPointPurchaseResponse> handlePurchase(@RequestBody RestPointPurchaseRequest request) {
        return ResponseEntity.ok(restPointService.processPurchase(request));
    }
}