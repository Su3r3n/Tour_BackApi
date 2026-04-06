package com.backapi.tour_backapi.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "moderator")
@Getter
@Setter
public class Moderator extends User {
    // специфичные поля для модератора будут здесь
}
