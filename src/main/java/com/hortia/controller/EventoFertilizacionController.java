package com.hortia.controller;

import com.hortia.dto.RegistrarEventoFertilizacionRequest;
import com.hortia.dto.EventoFertilizacionResponse;
import com.hortia.service.EventoFertilizacionService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/eventos/fertilizaciones")
public class EventoFertilizacionController {

    private final EventoFertilizacionService eventoFertilizacionService;

    public EventoFertilizacionController(
            EventoFertilizacionService eventoFertilizacionService) {
        this.eventoFertilizacionService = eventoFertilizacionService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EventoFertilizacionResponse registrar(
            @Valid @RequestBody RegistrarEventoFertilizacionRequest request) {

        return eventoFertilizacionService.registrar(request);
    }
}