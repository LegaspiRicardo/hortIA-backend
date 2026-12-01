
package com.hortia.repository;

import com.hortia.entity.Cultivo;
import com.hortia.entity.EstadoCultivo;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CultivoRepository extends JpaRepository<Cultivo, Long> {

    // Obtener todos los cultivos de un usuario
    List<Cultivo> findByUsuario_Id(Long usuarioId);

    // Obtener solamente los cultivos activos de un usuario
    List<Cultivo> findByUsuario_IdAndActivoTrue(Long usuarioId);

    // Filtrar cultivos de un usuario por estado
    List<Cultivo> findByUsuario_IdAndEstado(
            Long usuarioId,
            EstadoCultivo estado
    );

    // Obtener cultivos de un usuario correspondientes a una planta
    List<Cultivo> findByUsuario_IdAndPlanta_Id(
            Long usuarioId,
            Long plantaId
    );
}
