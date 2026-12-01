
package com.hortia.controller;

import com.hortia.dto.CultivoRequest;
import com.hortia.dto.CultivoResponse;
import com.hortia.service.CultivoService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cultivos")
public class CultivoController {

    private final CultivoService cultivoService;

    public CultivoController(CultivoService cultivoService) {
        this.cultivoService = cultivoService;
    }

    // Registrar un cultivo
    @PostMapping
    public ResponseEntity<CultivoResponse> registrar(
            @Valid @RequestBody CultivoRequest request) {

        CultivoResponse cultivo = cultivoService.registrar(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(cultivo);
    }

    // Obtener cultivos activos de un usuario
    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<CultivoResponse>> obtenerPorUsuario(
            @PathVariable Long usuarioId) {

        return ResponseEntity.ok(
                cultivoService.obtenerPorUsuario(usuarioId)
        );
    }

    // Obtener un cultivo por ID
    @GetMapping("/{id}")
    public ResponseEntity<CultivoResponse> obtenerPorId(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                cultivoService.obtenerPorId(id)
        );
    }

    // Actualizar un cultivo
    @PutMapping("/{id}")
    public ResponseEntity<CultivoResponse> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody CultivoRequest request) {

        return ResponseEntity.ok(
                cultivoService.actualizar(id, request)
        );
    }

    // Eliminar un cultivo (eliminación lógica)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @PathVariable Long id) {

        cultivoService.eliminar(id);

        return ResponseEntity.noContent().build();
    }
}
