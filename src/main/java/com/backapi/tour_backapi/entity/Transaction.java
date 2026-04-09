package com.backapi.tour_backapi.entity;

import com.backapi.tour_backapi.enums.TransactionStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
@Table(name = "transactions")
public class Transaction extends BaseEntity {
    
    private String licensePlate;
    
    private int peopleCount;
    
    // Для денег всегда лучше использовать BigDecimal, чтобы избежать проблем с округлением
    private BigDecimal amount;
    
    @Enumerated(EnumType.STRING)
    private TransactionStatus status;
    
    // Сюда можно сохранять токен, если платеж прошел успешно
    private String paymentToken;
}
