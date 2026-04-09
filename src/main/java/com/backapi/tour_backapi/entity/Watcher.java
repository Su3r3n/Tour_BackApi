package com.backapi.tour_backapi.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "watchers")
public class Watcher {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @ManyToOne(fetch =  FetchType.LAZY)
    @JoinColumn(name = "assigned_location_id")
    private Location assignedLocation;


}
