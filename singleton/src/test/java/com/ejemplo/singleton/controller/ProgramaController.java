package com.ejemplo.singleton.controller;

import com.ejemplo.singleton.service.EstadisticasService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/programas")
public class ProgramaController {

    private final EstadisticasService estadisticasService;

    public ProgramaController(EstadisticasService estadisticasService) {
        this.estadisticasService = estadisticasService;
    }

    @GetMapping
    public String listarProgramas() {
        estadisticasService.incrementarProgramas();
        return "Lista de programas consultada.";
    }
}