package com.backapi.tour_backapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication
@EntityScan("com/backapi/tour_backapi/entity")
public class TourBackApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(TourBackApiApplication.class, args);

    }

}
