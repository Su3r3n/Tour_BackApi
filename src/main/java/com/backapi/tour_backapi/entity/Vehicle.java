package com.backapi.tour_backapi.entity;

import com.backapi.tour_backapi.enums.VehicleType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.antlr.v4.runtime.misc.NotNull;
import org.springframework.lang.NonNull;

@Entity
@Table(name = "vehicles")
@Getter
@Setter

public class Vehicle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String plateNumber;

    @Column
    private String model;

    @Column
    @Enumerated(EnumType.STRING)
    private VehicleType vehicleType;

}
