package com.backapi.tour_backapi.repository;

import com.backapi.tour_backapi.entity.TouristProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface TouristProfileRepository extends JpaRepository<TouristProfile, UUID> {
    // Этот метод нам очень понадобится на СЛОЕ 2 для "магии склейки"
    Optional<TouristProfile> findByPaymentToken(String paymentToken);
}