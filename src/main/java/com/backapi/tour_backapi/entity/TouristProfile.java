package com.backapi.tour_backapi.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "tourist_profiles")
public class TouristProfile extends BaseEntity {

    // Тот самый уникальный токен карты от банка
    private String paymentToken;

    // Привязываем номер авто к этому профилю
    private String licensePlate;

    // Количество людей (может пригодиться для аналитики)
    private int peopleCount;
}