package com.backapi.tour_backapi.repository;

import com.backapi.tour_backapi.entity.Visit;
import com.backapi.tour_backapi.enums.VisitStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface VisitRepository extends JpaRepository<Visit, Long> {
    Optional<Visit> findTopByVehicleIdAndStatusOrderByEntryTimeDesc(Long vehicleId, VisitStatus status);
}
