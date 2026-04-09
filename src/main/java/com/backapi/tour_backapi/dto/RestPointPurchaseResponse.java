package com.backapi.tour_backapi.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RestPointPurchaseResponse {
    private boolean success;
    private String message;
    private String crossSellOffer; // Текст предложения (например, про лошадей)
}