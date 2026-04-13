package com.backapi.tour_backapi.dto;

import lombok.Data;

@Data
public class AiQueryRequest {
    private String question; // Например: "Сколько машин въехало сегодня и какая выручка?"
}