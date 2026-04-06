package com.backapi.tour_backapi.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "seller")
@Getter
@Setter
public class Seller extends User {
    // специфичные поля для продавца будут здесь
}
