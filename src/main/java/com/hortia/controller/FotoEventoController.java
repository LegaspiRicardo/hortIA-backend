
package com.hortia.controller;

import com.hortia.dto.FotoEventoResponse;
import com.hortia.service.FotoEventoService;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/fotos")
public class FotoEventoController {

    private final FotoEventoService fotoEventoService;

    public FotoEventoController(FotoEventoService fotoEventoService) {
        this.fotoEventoService = fotoEventoService;
    }

    // =====================================================
    // SUBIR FOTOGRAFÍA
    // =====================================================

    @PostMapping(
            value = "/evento/{eventoId}",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<FotoEventoResponse> subirFoto(
            @PathVariable Long eventoId,
            @RequestParam("archivo") MultipartFile archivo,
            @RequestParam(value = "descripcion", required = false) String descripcion
    ) throws IOException {

        FotoEventoResponse respuesta = fotoEventoService.subirFoto(
                eventoId,
                archivo,
                descripcion
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
    }

    // =====================================================
    // CONSULTAR FOTOGRAFÍAS
    // =====================================================

    @GetMapping("/evento/{eventoId}")
    public ResponseEntity<List<FotoEventoResponse>> listarFotos(
            @PathVariable Long eventoId
    ) {

        return ResponseEntity.ok(
                fotoEventoService.listarFotos(eventoId)
        );
    }

    // =====================================================
    // ELIMINAR FOTOGRAFÍA
    // =====================================================

    @DeleteMapping("/{fotoId}")
    public ResponseEntity<Void> eliminarFoto(
            @PathVariable Long fotoId
    ) throws IOException {

        fotoEventoService.eliminarFoto(fotoId);

        return ResponseEntity.noContent().build();
    }
}
