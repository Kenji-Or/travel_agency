package com.dev.evaluation.services;

import com.dev.evaluation.events.FlightSavedEvent;
import com.dev.evaluation.factories.FlightAlertFactory;
import com.dev.evaluation.models.Flight;
import com.dev.evaluation.repositories.FlightRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class FlightService {

    private final FlightRepository flightRepository;
    private final FlightAlertFactory alertFactory;
    private final ApplicationEventPublisher eventPublisher;

    @Transactional
    public Flight saveFlight(Flight flight) {
        boolean isNew = flight.getFlightNumber() == null || !flightRepository.existsById(flight.getFlightNumber());

        String alert = alertFactory.generateAlert(flight.getStatus());
        System.out.println("[SERVICE] Alerte générée par la Factory : " + alert);

        Flight savedFlight = flightRepository.save(flight);

        eventPublisher.publishEvent(new FlightSavedEvent(this, savedFlight, isNew ? "CREATE" : "UPDATE"));

        return savedFlight;
    }

    public List<Flight> getAllFlights() {
        return flightRepository.findAll();
    }

    public Optional<Flight> getFlightByNumber(String flightNumber) {
        return flightRepository.findById(flightNumber);
    }

    public void deleteFlight(String flightNumber) {
        flightRepository.deleteById(flightNumber);
    }

    public List<Flight> getFlightsSortedByPlane() {
        return flightRepository.findAllByOrderByPlaneNameAsc();
    }

    public List<Flight> getFlightsBetweenDates(LocalDateTime start, LocalDateTime end) {
        return flightRepository.findByDepartureTimeBetween(start, end);
    }

    public List<Flight> getTodayFlightsByDepartureCity(Integer cityId) {
        LocalDateTime startOfDay = LocalDateTime.of(LocalDate.now(), LocalTime.MIN);
        LocalDateTime endOfDay = LocalDateTime.of(LocalDate.now(), LocalTime.MAX);
        return flightRepository.findByDepartureCityIdAndDepartureTimeBetween(cityId, startOfDay, endOfDay);
    }
}
