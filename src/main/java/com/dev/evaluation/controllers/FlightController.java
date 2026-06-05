package com.dev.evaluation.controllers;

import com.dev.evaluation.models.Flight;
import com.dev.evaluation.repositories.CityRepository;
import com.dev.evaluation.repositories.PlaneRepository;
import com.dev.evaluation.services.FlightService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@Controller
@RequestMapping("/flights")
@RequiredArgsConstructor
public class FlightController {

    private final FlightService flightService;
    private final PlaneRepository planeRepository;
    private final CityRepository cityRepository;

    @GetMapping
    public String listFlights(@RequestParam(required = false) String sort,
                             @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
                             @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end,
                             @RequestParam(required = false) Integer cityId,
                             Model model) {
        if ("plane".equals(sort)) {
            model.addAttribute("flights", flightService.getFlightsSortedByPlane());
        } else if (start != null && end != null) {
            model.addAttribute("flights", flightService.getFlightsBetweenDates(start, end));
        } else if (cityId != null) {
            model.addAttribute("flights", flightService.getTodayFlightsByDepartureCity(cityId));
        } else {
            model.addAttribute("flights", flightService.getAllFlights());
        }
        model.addAttribute("cities", cityRepository.findAll());
        return "flights/list";
    }

    @GetMapping("/new")
    public String newFlight(Model model) {
        model.addAttribute("flight", new Flight());
        model.addAttribute("planes", planeRepository.findAll());
        model.addAttribute("cities", cityRepository.findAll());
        return "flights/form";
    }

    @GetMapping("/edit/{id}")
    public String editFlight(@PathVariable String id, Model model) {
        flightService.getFlightByNumber(id).ifPresent(f -> model.addAttribute("flight", f));
        model.addAttribute("planes", planeRepository.findAll());
        model.addAttribute("cities", cityRepository.findAll());
        return "flights/form";
    }

    @PostMapping("/save")
    public String saveFlight(@ModelAttribute Flight flight) {
        flightService.saveFlight(flight);
        return "redirect:/flights";
    }
}
