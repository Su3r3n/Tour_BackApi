package com.backapi.tour_backapi.controller;

import com.backapi.tour_backapi.dto.FeedResponseDTO;
import com.backapi.tour_backapi.dto.LocationDTO;
import com.backapi.tour_backapi.entity.Location;
import com.backapi.tour_backapi.service.LocationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/locations")
public class LocationsController {
    private final LocationService service;

    @GetMapping("/{locationId}")
    public ResponseEntity<LocationDTO> getLocation(@PathVariable long locationId){
        return ResponseEntity.ok(service.findLocationById(locationId));
    }

    @GetMapping("/{locationId}/feed")
    public ResponseEntity<FeedResponseDTO> getLocationFeed(@PathVariable Long locationId, @RequestParam Double lat, @RequestParam Double lng, @RequestParam(defaultValue = "20") Integer limit){
        return ResponseEntity.ok(service.getLocationFeed(locationId,lat,lng, limit));
    }
}
