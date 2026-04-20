package com.backapi.tour_backapi.dto;

import com.backapi.tour_backapi.enums.Currency;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

import java.util.List;


@Getter
@Setter
@Data
public class ExperienceItemDTO {
    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private Currency currency; // USD or KGS
    private BigDecimal originalPrice;
    private Double rating;
    private Integer reviewCount;
    private Integer durationHours;
    private Double distanceKm;
    private Integer maxGuests;
    private String imageUrl;
    private List<String> badges;
    private String availability; // available_now, unavailable
    private List<String> tags;


}
