
package com.hortia.controller;

import com.hortia.entity.Planta;
import com.hortia.service.PlantaService;
import com.hortia.dto.PlantaRequest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;


import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/api/plantas")
public class PlantaController {

    private final PlantaService plantaService;

    public PlantaController(PlantaService plantaService) {
        this.plantaService = plantaService;
    }

    @GetMapping
    public List<Planta> obtenerTodas() {
        return plantaService.obtenerTodas();
    }

    @GetMapping("/{id}")
    public Planta obtenerPorId(@PathVariable Long id) {
        return plantaService.obtenerPorId(id);
    }

    @GetMapping("/categoria/{categoria}")
    public List<Planta> obtenerPorCategoria(@PathVariable String categoria) {
        return plantaService.obtenerPorCategoria(categoria);
    }

    @GetMapping("/buscar")
    public List<Planta> buscarPorNombre(@RequestParam String nombre) {
        return plantaService.buscarPorNombre(nombre);
    }

    @GetMapping("/filtrar")
    public List<Planta> buscarConFiltros(
            @RequestParam(required = false) String nombre,
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) String dificultad) {

        return plantaService.buscarConFiltros(
                nombre,
                categoria,
                dificultad);
    }

    @GetMapping("/pagina")
    public Page<Planta> obtenerPaginasPaginadas(
            @PageableDefault(size = 5) Pageable pageable) {
        return plantaService.obtenerTodasPaginadas(pageable);
    }

    @GetMapping("/filtrar-paginadas")
    public Page<Planta> buscarConFiltrosPaginados(
            @RequestParam(required = false) String nombre,
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) String dificultad,
            Pageable pageable) {
        return plantaService.buscarConFiltrosPaginados(nombre, categoria, dificultad, pageable);
    }

    @PostMapping
    public ResponseEntity<Planta> crear(
            @Valid @RequestBody PlantaRequest request) {
        Planta nuevaPlanta = plantaService.crear(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(nuevaPlanta);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Planta> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody PlantaRequest request) {

        Planta plantaActualizada = plantaService.actualizar(id, request);

        return ResponseEntity.ok(plantaActualizada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
        plantaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

}
