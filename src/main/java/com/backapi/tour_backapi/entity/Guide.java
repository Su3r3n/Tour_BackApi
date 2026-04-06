package com.backapi.tour_backapi.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "guide")
@Getter
@Setter
public class Guide extends User {
    // специфичные поля для гида будут здесь
}
