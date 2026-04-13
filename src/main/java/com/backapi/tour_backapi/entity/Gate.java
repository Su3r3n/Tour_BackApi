package com.backapi.tour_backapi.entity;

import com.backapi.tour_backapi.enums.GateStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Setter
@Getter
@Table(name ="gates")
public class Gate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY) // Указываем связь
    @JoinColumn(name = "location_id")   // Указываем имя колонки в БД
    private Location gate_location;

    private String name;

    @Enumerated(EnumType.STRING)
    private GateStatus gateStatus;
}
