
package com.hortia.controller;

import com.hortia.dto.EventoCultivoRequest;
import com.hortia.dto.EventoCultivoResponse;
import com.hortia.service.EventoCultivoService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/eventos")
public class EventoCultivoController {

    private final EventoCultivoService eventoCultivoService;

    public EventoCultivoController(EventoCultivoService eventoCultivoService) {
        this.eventoCultivoService = eventoCultivoService;
    }

    // Registrar un evento
    @PostMapping
    public ResponseEntity<EventoCultivoResponse> registrar(
            @Valid @RequestBody EventoCultivoRequest request) {

        EventoCultivoResponse evento = eventoCultivoService.registrar(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(evento);
    }

    // Consultar eventos de un cultivo
    @GetMapping("/cultivo/{cultivoId}")
    public ResponseEntity<List<EventoCultivoResponse>> obtenerPorCultivo(
            @PathVariable Long cultivoId) {

        return ResponseEntity.ok(
                eventoCultivoService.obtenerPorCultivo(cultivoId));
    }

    // Consultar un evento por ID
    @GetMapping("/{id}")
    public ResponseEntity<EventoCultivoResponse> obtenerPorId(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                eventoCultivoService.obtenerPorId(id));
    }

    // Actualizar un evento
    @PutMapping("/{id}")
    public ResponseEntity<EventoCultivoResponse> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody EventoCultivoRequest request) {

        return ResponseEntity.ok(
                eventoCultivoService.actualizar(id, request));
    }

    // Eliminar un evento
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {

        eventoCultivoService.eliminar(id);

        return ResponseEntity.noContent().build();
    }

}
