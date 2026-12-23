package com.hortia.service;

import com.hortia.entity.CatalogoPlaga;
import com.hortia.repository.CatalogoPlagaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CatalogoPlagaService {

    private final CatalogoPlagaRepository catalogoPlagaRepository;

    public CatalogoPlagaService(CatalogoPlagaRepository catalogoPlagaRepository) {
        this.catalogoPlagaRepository = catalogoPlagaRepository;
    }

    @Transactional(readOnly = true)
    public List<CatalogoPlaga> obtenerTodas() {
        return catalogoPlagaRepository.findByActivaTrue();
    }
}