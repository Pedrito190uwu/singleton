package com.ejemplo.singleton.controller;

import com.ejemplo.singleton.service.EstadisticasService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/instructores")
public class InstructorController {

    private final EstadisticasService estadisticasService;

    public InstructorController(EstadisticasService estadisticasService) {
        this.estadisticasService = estadisticasService;
    }

    @GetMapping
    public String listarInstructores() {
        estadisticasService.incrementarInstructores();
        return "Lista de instructores consultada.";
    }
}