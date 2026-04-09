package com.backapi.tour_backapi.dto;

import lombok.Data;
import java.util.UUID;

@Data
public class PaymentCallbackRequest {
    private UUID transactionId;
    private String securePaymentToken;
}