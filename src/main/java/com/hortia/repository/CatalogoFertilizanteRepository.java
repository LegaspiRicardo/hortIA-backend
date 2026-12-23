package com.hortia.repository;

import com.hortia.entity.CatalogoFertilizante;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;


public interface CatalogoFertilizanteRepository extends JpaRepository <CatalogoFertilizante, Long>{
    List<CatalogoFertilizante> findByActivoTrue();
}