package com.backapi.tour_backapi.entity;

import com.backapi.tour_backapi.enums.VisitStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name ="visits")
public class Visit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "vehicle_id")
    private Vehicle vehicle;

    @ManyToOne
    @JoinColumn(name = "gate_id")
    private Gate gate;


    @ManyToOne
    @JoinColumn(name = "profile_id", nullable = false)
    private TouristProfile profile;

    @Column
    private LocalDateTime timestamp;


    private int peopleCount;

    @Enumerated
    private VisitStatus status;
}
