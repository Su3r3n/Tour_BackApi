package com.backapi.tour_backapi.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
public class ExperienceDetailDTO extends ExperienceItemDTO{
    private String fullDescription;
    private String locationArea;
    private List<String> highlights;
    private List<String> whatToBring;
    private List<String> whatsIncluded;
    private MeetingPointDto meetingPoint;
    private String cancellationPolicy;
    private Boolean availableToday;
    private Boolean instantConfirmation;
    private Boolean certifiedGuides;
    private String officialPartner;
    private Integer discountPercent;
    private List<String> photos;
    private ReviewSummaryDto reviews;

    @Data
    public static class MeetingPointDto {
        private String description;
        private CoordinatesDto coordinates;

        @Data
        public static class CoordinatesDto {
            private Double latitude;
            private Double longitude;
        }
    }

    @Data
    public static class ReviewSummaryDto {
        private Double rating;
        private Integer count;
    }
}

