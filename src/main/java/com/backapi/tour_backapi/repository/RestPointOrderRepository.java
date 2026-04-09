package com.backapi.tour_backapi.repository;

import com.backapi.tour_backapi.entity.RestPointOrder;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface RestPointOrderRepository extends JpaRepository<RestPointOrder, UUID> {
}