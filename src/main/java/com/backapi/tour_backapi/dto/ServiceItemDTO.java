package com.backapi.tour_backapi.dto;

import com.backapi.tour_backapi.enums.Currency;
import lombok.Data;

import java.math.BigDecimal;

import java.util.List;

@Data
public class ServiceItemDTO {
    private Long id;
    private String type; // food, drink, shower, wifi
    private String name;
    private String description;
    private BigDecimal price;
    private Currency currency; // KGS
    private Double rating;
    private Integer reviewCount;
    private Integer durationMin;
    private String imageUrl;
    private List<String> tags;


}
