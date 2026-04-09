package com.backapi.tour_backapi.dto;

import lombok.Data;

@Data
public class EntryRegistrationRequest {
    private String licensePlate;
    private int peopleCount;
}