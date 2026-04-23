package com.backapi.tour_backapi.service;

import com.backapi.tour_backapi.dto.ExperienceDetailDTO;
import com.backapi.tour_backapi.dto.ExperienceItemDTO;
import com.backapi.tour_backapi.dto.ExperiencesResponseDTO;
import com.backapi.tour_backapi.entity.Experience;
import com.backapi.tour_backapi.repository.ExperienceRepository;
import lombok.AllArgsConstructor;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.core.type.TypeReference;
import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class ExperienceService {
    private final ExperienceRepository experienceRepository;
    private final ObjectMapper objectMapper;
    public ExperiencesResponseDTO getExperiences(String category, String duration,
                                                 String sort, Double lat, Double lng,
                                                 Double radiusKm) {
        ExperiencesResponseDTO response = new ExperiencesResponseDTO();

        List<Experience> experiences = experienceRepository.findByCategoryAndDurationType(category, duration);

        // Filter by distance if coordinates provided
        if (lat != null && lng != null && radiusKm != null) {
            experiences = experiences.stream()
                    .filter(e -> calculateDistance(lat, lng, e.getMeetingPoint().getLatitude(),
                            e.getMeetingPoint().getLongitude()) <= radiusKm)
                    .collect(Collectors.toList());
        }

        // Sort
        if ("price_asc".equals(sort)) {
            experiences.sort((e1, e2) -> e1.getPrice().compareTo(e2.getPrice()));
        } else if ("rating".equals(sort)) {
            experiences.sort((e1, e2) -> e2.getRating().compareTo(e1.getRating()));
        }

        response.setTotal(experiences.size());
        response.setAvailableNow((int) experiences.stream().filter(e -> "available_now".equals(e.getAvailability())).count());
        response.setPopularNearby(4); // Simplified logic
        response.setResults(experiences.stream().map(this::convertToDto).collect(Collectors.toList()));

        return response;
    }

    public ExperienceDetailDTO getExperience(Long experienceId) {
        Experience experience = experienceRepository.findById(experienceId)
                .orElseThrow(() -> new RuntimeException("Experience not found"));
        return convertToDetailDto(experience);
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

    private ExperienceDetailDTO convertToDetailDto(Experience experience) {
        ExperienceDetailDTO dto = new ExperienceDetailDTO();
        // Copy base fields
        dto.setId(experience.getId());
        dto.setName(experience.getName());
        dto.setDescription(experience.getDescription());
        dto.setFullDescription(experience.getFullDescription());
        dto.setPrice(experience.getPrice());
        dto.setCurrency(experience.getCurrency());
        dto.setOriginalPrice(experience.getOriginalPrice());
        dto.setRating(experience.getRating());
        dto.setReviewCount(experience.getReviewCount());
        dto.setDurationHours(experience.getDurationHours());
        dto.setDistanceKm(experience.getDistanceKm());
        dto.setMaxGuests(experience.getMaxGuests());
        dto.setImageUrl(experience.getImageUrl());
        dto.setLocationArea(experience.getLocationArea());
        dto.setCancellationPolicy(experience.getCancellationPolicy());
        dto.setAvailableToday(experience.getAvailableToday());
        dto.setInstantConfirmation(experience.getInstantConfirmation());
        dto.setCertifiedGuides(experience.getCertifiedGuides());
        dto.setOfficialPartner(experience.getOfficialPartner());
        dto.setDiscountPercent(experience.getDiscountPercent());

        try {
            dto.setBadges(objectMapper.readValue(experience.getBadges(), new TypeReference<>() {}));
            dto.setTags(objectMapper.readValue(experience.getTags(), new TypeReference<>() {}));
            dto.setHighlights(objectMapper.readValue(experience.getHighlights(), new TypeReference<>() {}));
            dto.setWhatToBring(objectMapper.readValue(experience.getWhatToBring(), new TypeReference<>() {}));
            dto.setWhatsIncluded(objectMapper.readValue(experience.getWhatsIncluded(), new TypeReference<>() {}));
            dto.setPhotos(objectMapper.readValue(experience.getPhotos(), new TypeReference<>() {}));
        } catch (Exception e) {
            // Set empty lists
        }

        ExperienceDetailDTO.MeetingPointDto meetingPoint = new ExperienceDetailDTO.MeetingPointDto();
        meetingPoint.setDescription(experience.getMeetingPoint().getDescription());
        ExperienceDetailDTO.MeetingPointDto.CoordinatesDto coords = new ExperienceDetailDTO.MeetingPointDto.CoordinatesDto();
        coords.setLatitude(experience.getMeetingPoint().getLatitude());
        coords.setLongitude(experience.getMeetingPoint().getLongitude());
        meetingPoint.setCoordinates(coords);
        dto.setMeetingPoint(meetingPoint);

        ExperienceDetailDTO.ReviewSummaryDto reviews = new ExperienceDetailDTO.ReviewSummaryDto();
        reviews.setRating(experience.getRating());
        reviews.setCount(experience.getReviewCount());
        dto.setReviews(reviews);

        return dto;
    }

    private double calculateDistance(double lat1, double lon1, double lat2, double lon2) {
        double R = 6371; // Earth's radius in km
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);
        double a = Math.sin(dLat/2) * Math.sin(dLat/2) +
                Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2)) *
                        Math.sin(dLon/2) * Math.sin(dLon/2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1-a));
        return R * c;
    }
}

