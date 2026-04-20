package com.backapi.tour_backapi.service;

import com.backapi.tour_backapi.dto.ExperienceItemDTO;
import com.backapi.tour_backapi.dto.FeedResponseDTO;
import com.backapi.tour_backapi.dto.LocationDTO;
import com.backapi.tour_backapi.dto.ServiceItemDTO;
import com.backapi.tour_backapi.entity.Experience;
import com.backapi.tour_backapi.entity.Location;
//import com.backapi.tour_backapi.mapper.LocationMapper;
import com.backapi.tour_backapi.entity.ServiceItem;
import com.backapi.tour_backapi.repository.ExperienceRepository;
import com.backapi.tour_backapi.repository.LocationRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.core.type.TypeReference;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class LocationService {
    private final LocationRepository locationRepository;
    private final ObjectMapper objectMapper;
    private final ExperienceRepository experienceRepository;


    public LocationDTO findLocationById(long id){
        return convertToDto(locationRepository.findById(id).orElseThrow(()->new RuntimeException("Location not found")));
    }

    public FeedResponseDTO getLocationFeed(long locationId, Double lat, Double lng, Integer limit){
        Location location = locationRepository.findById(locationId)
                .orElseThrow(() -> new RuntimeException("Location not found"));

        FeedResponseDTO response = new FeedResponseDTO();
        // Get featured experiences

        List<Experience> featuredExperiences = experienceRepository.findAll(
                PageRequest.of(0, limit, Sort.by(Sort.Direction.DESC, "rating"))
        ).getContent();
        response.setFeatured(featuredExperiences.stream().map(this::convertToDto).collect(Collectors.toList()));

        // Get nearby experiences
        if (lat != null && lng != null) {
            List<Experience> nearbyExperiences = experienceRepository.findNearby(lat, lng, 50.0);
            response.setNearby(nearbyExperiences.stream().limit(limit).map(this::convertToDto).collect(Collectors.toList()));
        }

        return response;
    }

    private LocationDTO convertToDto(Location location) {
        LocationDTO dto = new LocationDTO();
        dto.setId(location.getId());
        dto.setName(location.getName());
        dto.setDescription(location.getDescription());
        dto.setAltitude(location.getAltitude());

        LocationDTO.CoordinatesDto coords = new LocationDTO.CoordinatesDto();
        coords.setLatitude(location.getCoordinates().getLatitude());
        coords.setLongitude(location.getCoordinates().getLongitude());
        dto.setCoordinates(coords);

        try {
            dto.setAmenities(objectMapper.readValue(location.getAmenities(), new TypeReference<>() {}));
        } catch (Exception e) {
            dto.setAmenities(List.of());
        }

        dto.setPartner(location.getPartner());
        return dto;
    }

    private ServiceItemDTO convertToDto(ServiceItem service) {
        ServiceItemDTO dto = new ServiceItemDTO();
        dto.setId(service.getId());
        dto.setType(service.getType().name());
        dto.setName(service.getName());
        dto.setDescription(service.getDescription());
        dto.setPrice(service.getPrice());
        dto.setCurrency(service.getCurrency());
        dto.setRating(service.getRating());
        dto.setReviewCount(service.getReviewCount());
        dto.setDurationMin(service.getDurationMin());
        dto.setImageUrl(service.getImageUrl());
        try {
            dto.setTags(objectMapper.readValue(service.getTags(), new TypeReference<>() {}));
        } catch (Exception e) {
            dto.setTags(List.of());
        }
        return dto;
    }

    private ExperienceItemDTO convertToDto(Experience experience) {
        ExperienceItemDTO dto = new ExperienceItemDTO();
        dto.setId(experience.getId());
        dto.setName(experience.getName());
        dto.setDescription(experience.getDescription());
        dto.setPrice(experience.getPrice());
        dto.setCurrency(experience.getCurrency());
        dto.setOriginalPrice(experience.getOriginalPrice());
        dto.setRating(experience.getRating());
        dto.setReviewCount(experience.getReviewCount());
        dto.setDurationHours(experience.getDurationHours());
        dto.setDistanceKm(experience.getDistanceKm());
        dto.setMaxGuests(experience.getMaxGuests());
        dto.setImageUrl(experience.getImageUrl());
        dto.setAvailability(experience.getAvailability());
        try {
            dto.setBadges(objectMapper.readValue(experience.getBadges(), new TypeReference<>() {}));
            dto.setTags(objectMapper.readValue(experience.getTags(), new TypeReference<>() {}));
        } catch (Exception e) {
            dto.setBadges(List.of());
            dto.setTags(List.of());
        }
        return dto;
    }
}
