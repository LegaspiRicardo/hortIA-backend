
package com.hortia.service;

import com.hortia.dto.TipoEventoResponse;
import com.hortia.entity.TipoEvento;
import com.hortia.repository.TipoEventoRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class TipoEventoService {

    private final TipoEventoRepository tipoEventoRepository;

    public TipoEventoService(TipoEventoRepository tipoEventoRepository) {
        this.tipoEventoRepository = tipoEventoRepository;
    }

    public List<TipoEventoResponse> obtenerActivos() {

        return tipoEventoRepository.findByActivoTrue()
                .stream()
                .map(this::convertirAResponse)
                .toList();
    }

    private TipoEventoResponse convertirAResponse(TipoEvento tipoEvento) {

        return new TipoEventoResponse(
                tipoEvento.getId(),
                tipoEvento.getCodigo(),
                tipoEvento.getNombre(),
                tipoEvento.getActivo()
        );
    }
}
