package com.hortia.service;

import com.hortia.entity.CatalogoFertilizante;
import com.hortia.repository.CatalogoFertilizanteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CatalogoFertilizanteService {

    private final CatalogoFertilizanteRepository catalogoFertilizanteRepository;

    public CatalogoFertilizanteService(CatalogoFertilizanteRepository catalogoFertilizanteRepository) {
        this.catalogoFertilizanteRepository = catalogoFertilizanteRepository;
    }

    public List<CatalogoFertilizante> obtenerTodas() {
        return catalogoFertilizanteRepository.findByActivoTrue();
    }
}