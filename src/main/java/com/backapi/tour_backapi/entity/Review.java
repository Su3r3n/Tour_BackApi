package com.backapi.tour_backapi.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@EqualsAndHashCode(callSuper = true)
@Entity
@Getter
@Setter
@Data
@Table(name = "reviews")
public class Review extends BaseEntity {
    private Integer rating;
    private Integer count;

    @ManyToOne
    @JoinColumn(name = "experience_id")
    private Experience experience;
}
