package com.hortia.controller;

import com.hortia.dto.EventoPlagaResponse;
import com.hortia.dto.RegistrarEventoPlagaRequest;
import com.hortia.service.EventoPlagaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/eventos/plagas")
public class EventoPlagaController {

    private final EventoPlagaService eventoPlagaService;

    public EventoPlagaController(EventoPlagaService eventoPlagaService) {
        this.eventoPlagaService = eventoPlagaService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EventoPlagaResponse registrar(
            @Valid @RequestBody RegistrarEventoPlagaRequest request) {

        return eventoPlagaService.registrar(request);
    }
}