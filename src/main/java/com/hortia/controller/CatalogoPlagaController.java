package com.hortia.controller;

import com.hortia.entity.CatalogoPlaga;
import com.hortia.service.CatalogoPlagaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/plagas")
public class CatalogoPlagaController {

    private final CatalogoPlagaService catalogoPlagaService;

    public CatalogoPlagaController(CatalogoPlagaService catalogoPlagaService) {
        this.catalogoPlagaService = catalogoPlagaService;
    }

    @GetMapping
    public List<CatalogoPlaga> obtenerTodas() {
        return catalogoPlagaService.obtenerTodas();
    }
}