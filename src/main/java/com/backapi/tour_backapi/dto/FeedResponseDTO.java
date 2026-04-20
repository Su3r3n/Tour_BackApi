package com.backapi.tour_backapi.dto;

import com.backapi.tour_backapi.entity.Experience;
import com.backapi.tour_backapi.entity.ServiceItem;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Data
@Getter
@Setter
public class FeedResponseDTO {
    private List<ServiceItemDTO> popular;
    private List<ExperienceItemDTO> featured;
    private List<ExperienceItemDTO> nearby;
}
