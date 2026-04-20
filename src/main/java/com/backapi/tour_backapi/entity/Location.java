package com.backapi.tour_backapi.entity;

import jakarta.persistence.*;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
@Table(name ="locations")
public class Location extends BaseEntity {


    @Column(unique = true)
    private String name;

//    @Column(unique = true)
//    private String address;
//
//    @OneToMany(mappedBy = "gate_location")
//    private List<Gate> gates;
//
//    @OneToMany(mappedBy = "watcher_assigned_locations")
//    private List<Watcher> watchers;


    @Column
    private String description;

    @Embedded
    private Coordinates coordinates;


    @Column(columnDefinition = "TEXT")
    private String amenities;

    @Column
   private String partner;

    @Column
    private Double altitude;

    @Embeddable
    @Data
    public static class Coordinates{
    private Double latitude;
    private  Double longitude;
    }
}
