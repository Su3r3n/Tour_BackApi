package com.backapi.tour_backapi.entity;


import com.backapi.tour_backapi.enums.Currency;
import com.backapi.tour_backapi.enums.ServiceItemType;
import com.backapi.tour_backapi.enums.ServiceType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Getter
@Setter

@Table(name = "service_items")
public class ServiceItem extends BaseEntity {

    @Enumerated(EnumType.STRING)
    private ServiceItemType type;

    private String name;

    private String description;

    private BigDecimal price;

    @Enumerated(EnumType.STRING)
    private Currency currency;

    private  Double rating;

    private Integer reviewCount;

    private Integer durationMin;

    private String imageUrl;

    @Column(columnDefinition = "TEXT")
    private String tags;

    @ManyToOne
    @JoinColumn(name = "location_id")
    private Location location;

}
