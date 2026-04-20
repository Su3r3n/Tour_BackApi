package com.backapi.tour_backapi.repository;

import com.backapi.tour_backapi.entity.Experience;
import com.backapi.tour_backapi.entity.Location;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.awt.print.Pageable;
import java.util.List;

public interface LocationRepository extends JpaRepository<Location,Long> {

}
