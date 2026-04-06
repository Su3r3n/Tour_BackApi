package com.backapi.tour_backapi.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "tourist")
@Getter
@Setter
public class Tourist extends User {
    // специфичные поля для туриста будут здесь
}
