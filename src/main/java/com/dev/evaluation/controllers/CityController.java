package com.dev.evaluation.controllers;

import com.dev.evaluation.models.City;
import com.dev.evaluation.repositories.CityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cities")
@RequiredArgsConstructor
public class CityController {

    private final CityRepository cityRepository;

    @GetMapping
    public String listCities(Model model) {
        model.addAttribute("cities", cityRepository.findAll());
        return "cities/list";
    }

    @GetMapping("/new")
    public String newCity(Model model) {
        model.addAttribute("city", new City());
        return "cities/form";
    }

    @PostMapping("/save")
    public String saveCity(@ModelAttribute City city) {
        cityRepository.save(city);
        return "redirect:/cities";
    }
}
