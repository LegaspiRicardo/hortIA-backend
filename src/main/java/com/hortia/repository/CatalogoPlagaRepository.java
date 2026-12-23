package com.hortia.repository;

import com.hortia.entity.CatalogoPlaga;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CatalogoPlagaRepository extends JpaRepository<CatalogoPlaga, Long> {

    List<CatalogoPlaga> findByActivaTrue();

}