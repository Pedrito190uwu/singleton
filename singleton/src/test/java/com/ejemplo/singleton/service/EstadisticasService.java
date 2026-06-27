package com.ejemplo.singleton.service;

import org.springframework.stereotype.Service;

@Service
public class EstadisticasService {

    private int consultasAprendices = 0;
    private int consultasInstructores = 0;
    private int consultasProgramas = 0;

    public EstadisticasService() {
        System.out.println("EstadisticasService instanciado: " + this.hashCode());
    }

    public void incrementarAprendices() { consultasAprendices++; }
    public void incrementarInstructores() { consultasInstructores++; }
    public void incrementarProgramas() { consultasProgramas++; }

    public int getConsultasAprendices() { return consultasAprendices; }
    public int getConsultasInstructores() { return consultasInstructores; }
    public int getConsultasProgramas() { return consultasProgramas; }

    public int getTotalConsultas() {
        return consultasAprendices + consultasInstructores + consultasProgramas;
    }
}