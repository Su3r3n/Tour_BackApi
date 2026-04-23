package com.backapi.tour_backapi.dto;

import lombok.Data;

import java.util.List;

@Data
public class ExperiencesResponseDTO {

        private Integer total;
        private Integer availableNow;
        private Integer popularNearby;
        private List<ExperienceItemDTO> results;

}
