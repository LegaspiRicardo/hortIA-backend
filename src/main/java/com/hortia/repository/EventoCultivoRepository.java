
package com.hortia.repository;

import com.hortia.entity.EventoCultivo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EventoCultivoRepository extends JpaRepository<EventoCultivo, Long> {

    List<EventoCultivo> findByCultivo_IdOrderByFechaEventoDesc(Long cultivoId);
}
