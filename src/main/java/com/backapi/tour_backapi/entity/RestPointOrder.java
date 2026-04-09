package com.backapi.tour_backapi.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
@Table(name = "rest_point_orders")
public class RestPointOrder extends BaseEntity {

    private String itemName;
    
    private BigDecimal amount;

    // Связываем покупку с туристом (может быть null, если турист не проезжал шлагбаум)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tourist_profile_id")
    private TouristProfile touristProfile;

}