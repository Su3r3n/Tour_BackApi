package com.backapi.tour_backapi.entity;

import com.backapi.tour_backapi.enums.ServiceType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
@Table(name = "local_services")
public class LocalService extends BaseEntity {

    private String providerName;

    private ServiceType serviceType;

    private BigDecimal price;

    private ServiceType type;

    private Boolean isAvailable;
}
