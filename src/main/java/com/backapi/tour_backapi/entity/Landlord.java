package com.backapi.tour_backapi.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "landlord")
@Getter
@Setter
public class Landlord extends User {
    // специфичные поля для арендодателя будут здесь
}
