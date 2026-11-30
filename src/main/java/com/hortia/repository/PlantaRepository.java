
package com.hortia.repository;

import com.hortia.entity.Planta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface PlantaRepository extends JpaRepository<Planta, Long> {
    List<Planta> findByCategoriaAndActivaTrue(String categoria);

    List<Planta> findByActivaTrue();

    Page<Planta> findByActivaTrue(Pageable pageable);

    List<Planta> findByNombreContainingIgnoreCaseAndActivaTrue(String nombre);

    List<Planta> findByCategoriaAndDificultadAndActivaTrue(String categoria, String dificultad);

    @Query("""
                SELECT p FROM Planta p
                WHERE p.activa = true
                AND (:nombre IS NULL OR LOWER(p.nombre) LIKE LOWER(CONCAT('%', :nombre, '%')))
                AND (:categoria IS NULL OR p.categoria = :categoria)
                AND (:dificultad IS NULL OR p.dificultad = :dificultad)
            """)
    List<Planta> buscarConFiltros(
            @Param("nombre") String nombre,
            @Param("categoria") String categoria,
            @Param("dificultad") String dificultad);





    @Query("""
                SELECT p FROM Planta p
                WHERE p.activa = true
                AND (:nombre IS NULL OR LOWER(p.nombre) LIKE LOWER(CONCAT('%', :nombre, '%')))
                AND (:categoria IS NULL OR p.categoria = :categoria)
                AND (:dificultad IS NULL OR p.dificultad = :dificultad)
            """)
    Page<Planta> buscarConFiltrosPaginados(
            @Param("nombre") String nombre,
            @Param("categoria") String categoria,
            @Param("dificultad") String dificultad,
            Pageable pageable);

}
