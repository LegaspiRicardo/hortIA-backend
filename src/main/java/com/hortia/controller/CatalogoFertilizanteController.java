package com.hortia.controller;

import com.hortia.entity.CatalogoFertilizante;
import com.hortia.service.CatalogoFertilizanteService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/fertilizantes")
public class CatalogoFertilizanteController {

    private final CatalogoFertilizanteService catalogoFertilizanteService;

    public CatalogoFertilizanteController(CatalogoFertilizanteService catalogoFertilizanteService) {
        this.catalogoFertilizanteService = catalogoFertilizanteService;
    }

    @GetMapping
    public List<CatalogoFertilizante> obtenerTodas() {
        return catalogoFertilizanteService.obtenerTodas();
    }
}