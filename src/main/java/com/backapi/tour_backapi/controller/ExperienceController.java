package com.backapi.tour_backapi.controller;

import com.backapi.tour_backapi.dto.ExperiencesResponseDTO;
import com.backapi.tour_backapi.service.ExperienceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/experiences")
@RequiredArgsConstructor
public class ExperienceController {
    private final ExperienceService experienceService;

    @GetMapping
    public ResponseEntity<ExperiencesResponseDTO> getExperiences(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String duration,
            @RequestParam(defaultValue = "recommended") String sort,
            @RequestParam(required = false) Double lat,
            @RequestParam(required = false) Double lng,
            @RequestParam(defaultValue = "50") Double radiusKm) {
        return ResponseEntity.ok(experienceService.getExperiences(category, duration, sort, lat, lng, radiusKm));
    }
}
