package com.hortia.repository;

import com.hortia.entity.EventoPlaga;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EventoPlagaRepository extends JpaRepository<EventoPlaga, Long> {

    Optional<EventoPlaga> findByEvento_Id(Long eventoId);

}