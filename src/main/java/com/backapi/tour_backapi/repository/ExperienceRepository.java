package com.backapi.tour_backapi.repository;

import com.backapi.tour_backapi.entity.Experience;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.awt.print.Pageable;
import java.util.List;

@Repository
public interface ExperienceRepository extends JpaRepository<Experience,Long> {
    List<Experience> findByCategoryAndDurationType(String category, String durationType);

    @Query(value = "SELECT * FROM experiences e WHERE " +
            "(:lat IS NULL OR :lng IS NULL OR " +
            "(6371 * acos(cos(radians(:lat)) * cos(radians(e.latitude)) " +
            "* cos(radians(e.longitude) - radians(:lng)) + " +
            "sin(radians(:lat)) * sin(radians(e.latitude)))) < :radiusKm)",
            nativeQuery = true)
    List<Experience> findNearby(@Param("lat") Double lat,
                                @Param("lng") Double lng,
                                @Param("radiusKm") Double radiusKm);

    List<Experience> findByAvailability(String availability);

    @Query("SELECT e FROM Experience e ORDER BY e.rating DESC")
    List<Experience> findPopular(Pageable pageable);
}
