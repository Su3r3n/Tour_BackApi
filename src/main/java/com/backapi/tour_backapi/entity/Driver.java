package com.backapi.tour_backapi.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "driver")
@Getter
@Setter
public class Driver extends User {
    // специфичные поля для водителя будут здесь
}
