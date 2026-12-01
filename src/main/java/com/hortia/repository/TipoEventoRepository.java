
package com.hortia.repository;

import com.hortia.entity.TipoEvento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TipoEventoRepository extends JpaRepository<TipoEvento, Long> {

    List<TipoEvento> findByActivoTrue();
}
