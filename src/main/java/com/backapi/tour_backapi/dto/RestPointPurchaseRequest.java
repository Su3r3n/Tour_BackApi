package com.backapi.tour_backapi.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class RestPointPurchaseRequest {
    private String securePaymentToken;
    private String itemName;
    private BigDecimal amount;
}