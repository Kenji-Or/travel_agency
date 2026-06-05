package com.dev.evaluation.repositories;

import com.dev.evaluation.models.Flight;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface FlightRepository extends JpaRepository<Flight, String> {

    // 1. Liste des vols triés par avion par nom
    List<Flight> findAllByOrderByPlaneNameAsc();

    // 2. Liste des vols au départ sur une période donnée
    List<Flight> findByDepartureTimeBetween(LocalDateTime start, LocalDateTime end);

    // 3. Liste des vols d'une ville de départ pour une période (ex: la journée)
    List<Flight> findByDepartureCityIdAndDepartureTimeBetween(Integer cityId, LocalDateTime start, LocalDateTime end);
}
