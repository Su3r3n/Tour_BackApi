package com.backapi.tour_backapi.dto;

import com.backapi.tour_backapi.entity.Location;
import lombok.*;

import java.util.List;
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class LocationDTO {
        private Long id;
        private String name;
        private String description;
        private Double altitude;
        private CoordinatesDto coordinates;
        private List<String> amenities;
        private String partner;

        @Data
        public static class CoordinatesDto {
            private Double latitude;
            private Double longitude;
        }

}
