package com.backapi.tour_backapi.dto;

import com.backapi.tour_backapi.enums.UserRole;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest {
    private String email;
    private String password;
    private UserRole role; // USER, DRIVER, etc.
}
