package com.hortia.service;

import com.hortia.dto.EventoPlagaResponse;
import com.hortia.dto.RegistrarEventoPlagaRequest;
import com.hortia.entity.*;
import com.hortia.repository.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class EventoPlagaService {

    private final EventoCultivoRepository eventoCultivoRepository;
    private final EventoPlagaRepository eventoPlagaRepository;
    private final CultivoRepository cultivoRepository;
    private final TipoEventoRepository tipoEventoRepository;
    private final CatalogoPlagaRepository catalogoPlagaRepository;

    public EventoPlagaService(
            EventoCultivoRepository eventoCultivoRepository,
            EventoPlagaRepository eventoPlagaRepository,
            CultivoRepository cultivoRepository,
            TipoEventoRepository tipoEventoRepository,
            CatalogoPlagaRepository catalogoPlagaRepository) {

        this.eventoCultivoRepository = eventoCultivoRepository;
        this.eventoPlagaRepository = eventoPlagaRepository;
        this.cultivoRepository = cultivoRepository;
        this.tipoEventoRepository = tipoEventoRepository;
        this.catalogoPlagaRepository = catalogoPlagaRepository;
    }

    @Transactional
    public EventoPlagaResponse registrar(RegistrarEventoPlagaRequest request) {

        // Validar cultivo
        Cultivo cultivo = cultivoRepository.findById(request.getCultivoId())
                .filter(Cultivo::getActivo)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "No se encontró el cultivo o está inactivo."
                ));

        // Obtener y validar tipo de evento PEST
        TipoEvento tipoEvento = tipoEventoRepository.findById(2L)
                .filter(TipoEvento::getActivo)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "No se encontró el tipo de evento de plaga."
                ));

        if (!"PEST".equals(tipoEvento.getCodigo())) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "El tipo de evento configurado no corresponde a una plaga."
            );
        }

        // Validar plaga
        CatalogoPlaga plaga = catalogoPlagaRepository.findById(request.getPlagaId())
                .filter(CatalogoPlaga::getActiva)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "No se encontró la plaga o está inactiva."
                ));

        // Validar tratamiento
        if (Boolean.TRUE.equals(request.getTratamientoAplicado())) {

            if (request.getTratamiento() == null ||
                    request.getTratamiento().isBlank()) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Debes indicar el tratamiento aplicado."
                );
            }

            if ((request.getCantidad() == null) !=
                    (request.getUnidad() == null || request.getUnidad().isBlank())) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Debes proporcionar tanto la cantidad como la unidad."
                );
            }

        } else {
            request.setTratamiento(null);
            request.setCantidad(null);
            request.setUnidad(null);
        }

        // Crear evento general
        EventoCultivo evento = new EventoCultivo();
        evento.setCultivo(cultivo);
        evento.setTipoEvento(tipoEvento);
        evento.setTitulo(request.getTitulo().trim());
        evento.setDescripcion(request.getDescripcion());

        evento = eventoCultivoRepository.save(evento);

        // Crear detalle de plaga
        EventoPlaga eventoPlaga = new EventoPlaga();
        eventoPlaga.setEvento(evento);
        eventoPlaga.setPlaga(plaga);
        eventoPlaga.setTratamientoAplicado(request.getTratamientoAplicado());
        eventoPlaga.setTratamiento(request.getTratamiento());
        eventoPlaga.setCantidad(request.getCantidad());
        eventoPlaga.setUnidad(request.getUnidad());
        eventoPlaga.setNotas(request.getNotas());

        eventoPlaga = eventoPlagaRepository.save(eventoPlaga);

        return new EventoPlagaResponse(
                eventoPlaga.getId(),
                evento.getId(),
                plaga.getId(),
                plaga.getNombre(),
                plaga.getNombreCientifico(),
                eventoPlaga.getTratamientoAplicado(),
                eventoPlaga.getTratamiento(),
                eventoPlaga.getCantidad(),
                eventoPlaga.getUnidad(),
                eventoPlaga.getNotas()
        );
    }
}