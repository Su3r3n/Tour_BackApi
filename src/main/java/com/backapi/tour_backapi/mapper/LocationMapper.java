//package com.backapi.tour_backapi.mapper;
//
//
//import com.backapi.tour_backapi.dto.LocationDTO;
//import com.backapi.tour_backapi.entity.Location;
//import com.fasterxml.jackson.core.type.TypeReference;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Component;
//
//import java.util.List;
//
//@Component
//@RequiredArgsConstructor
//public class LocationMapper {
//private final ObjectMapper objectMapper;
//
//    public LocationDTO toDTO(Location location){
//        LocationDTO dto = new LocationDTO();
//        dto.setId(location.getId());
//        dto.setName(location.getName());
//        dto.setDescription(location.getDescription());
//        dto.setPartner(location.getPartner());
//        dto.setAltitude(location.getAltitude());
//
//        LocationDTO.CoordinatesDto coords = new LocationDTO.CoordinatesDto();
//        coords.setLatitude(location.getCoordinates().getLatitude());
//        coords.setLongitude(location.getCoordinates().getLongitude());
//
//
//        dto.setCoordinates(coords);
//        try {
//            dto.setAmenities(objectMapper.readValue(location.getAmenities(), new TypeReference<List<String>>() {}));
//        } catch (Exception e) {
//            dto.setAmenities(List.of());
//        }
//
//        return dto;
//    }
//}
