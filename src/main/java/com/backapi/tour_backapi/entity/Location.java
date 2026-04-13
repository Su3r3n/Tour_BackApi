package com.backapi.tour_backapi.entity;

import jakarta.persistence.*;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
@Table(name ="locations")
public class Location {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String name;

    @Column(unique = true)
    private String address;

    @OneToMany(mappedBy = "gate_location")
    private List<Gate> gates;

    @OneToMany(mappedBy = "watcher_assigned_locations")
    private List<Watcher> watchers;
}
