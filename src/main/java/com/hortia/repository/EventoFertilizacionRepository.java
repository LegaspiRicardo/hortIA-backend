package com.hortia.repository;

import com.hortia.entity.EventoFertilizacion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EventoFertilizacionRepository extends JpaRepository<EventoFertilizacion, Long> {

    Optional<EventoFertilizacion> findByEvento_Id(Long eventoId);

}