package com.backapi.tour_backapi.entity;

import com.backapi.tour_backapi.enums.Currency;
import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name = "experiences")
@Getter
@Setter
public class Experience extends BaseEntity{

    private String name;
    private String description;

    @Column(length = 5000)
    private String fullDescription;

    private BigDecimal price;

    @Enumerated(EnumType.STRING)
    private Currency currency; // USD or KGS
    private BigDecimal originalPrice;
    private Double rating;
    private Integer reviewCount;
    private Integer durationHours;
    private Double distanceKm;
    private Integer maxGuests;
    private String imageUrl;

    @Column(columnDefinition = "TEXT")
    private String badges; // JSON array

    private String category; // horse-trekking, etc.
    private String durationType; // half-day, full-day, multi-day
    private String locationArea;
    private String availability; // available_now, unavailable

    @Column(columnDefinition = "TEXT")
    private String tags; // JSON array

    @Column(columnDefinition = "TEXT")
    private String highlights; // JSON array

    @Column(columnDefinition = "TEXT")
    private String whatToBring; // JSON array

    @Column(columnDefinition = "TEXT")
    private String whatsIncluded; // JSON array

    @Embedded
    private MeetingPoint meetingPoint;

    private String cancellationPolicy;
    private Boolean availableToday;
    private Boolean instantConfirmation;
    private Boolean certifiedGuides;
    private String officialPartner;
    private Integer discountPercent;

    @Column(columnDefinition = "TEXT")
    private String photos; // JSON array of URLs

    @OneToMany(mappedBy = "experience", cascade = CascadeType.ALL)
    private List<Review> reviews = new ArrayList<>();

    @Embeddable
    @Data
    public static class MeetingPoint {
        @Column(name = "meeting_description")
        private String description;
        private Double latitude;
        private Double longitude;
    }
}
