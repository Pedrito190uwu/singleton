package com.ejemplo.singleton.controller;

import com.ejemplo.singleton.service.EstadisticasService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/aprendices")
public class AprendizController {

    private final EstadisticasService estadisticasService;

    public AprendizController(EstadisticasService estadisticasService) {
        this.estadisticasService = estadisticasService;
    }

    @GetMapping
    public String listarAprendices() {
        estadisticasService.incrementarAprendices();
        return "Lista de aprendices consultada.";
    }
}