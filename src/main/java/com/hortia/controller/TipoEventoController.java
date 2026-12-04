
package com.hortia.controller;

import com.hortia.dto.TipoEventoResponse;
import com.hortia.service.TipoEventoService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tipos-evento")
public class TipoEventoController {

    private final TipoEventoService tipoEventoService;

    public TipoEventoController(TipoEventoService tipoEventoService) {
        this.tipoEventoService = tipoEventoService;
    }

    @GetMapping
    public ResponseEntity<List<TipoEventoResponse>> obtenerActivos() {

        return ResponseEntity.ok(tipoEventoService.obtenerActivos());
    }
}
