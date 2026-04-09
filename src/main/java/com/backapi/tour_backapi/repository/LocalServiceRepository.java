package com.backapi.tour_backapi.repository;

import com.backapi.tour_backapi.entity.LocalService;
import com.backapi.tour_backapi.enums.ServiceType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LocalServiceRepository extends JpaRepository<LocalService, Long> {
    List<LocalService> findByTypeAndIsAvailableTrue(ServiceType type);
}
