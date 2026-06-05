package com.dev.evaluation.controllers;

import com.dev.evaluation.models.Plane;
import com.dev.evaluation.repositories.PlaneRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/aircrafts")
@RequiredArgsConstructor
public class PlaneController {

    private final PlaneRepository planeRepository;

    @GetMapping
    public String listPlanes(Model model) {
        model.addAttribute("planes", planeRepository.findAll());
        return "planes/list";
    }

    @GetMapping("/new")
    public String newPlane(Model model) {
        model.addAttribute("plane", new Plane());
        return "planes/form";
    }

    @PostMapping("/save")
    public String savePlane(@ModelAttribute Plane plane) {
        planeRepository.save(plane);
        return "redirect:/aircrafts";
    }
}
