package com.hortia.service;

import com.hortia.dto.RegistrarEventoFertilizacionRequest;
import com.hortia.dto.EventoFertilizacionResponse;
import com.hortia.entity.*;
import com.hortia.repository.*;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.Objects;

@Service
public class EventoFertilizacionService {

    private final EventoCultivoRepository eventoCultivoRepository;
    private final EventoFertilizacionRepository eventoFertilizacionRepository;
    private final CultivoRepository cultivoRepository;
    private final TipoEventoRepository tipoEventoRepository;
    private final CatalogoFertilizanteRepository catalogoFertilizanteRepository;

    public EventoFertilizacionService(
            EventoCultivoRepository eventoCultivoRepository,
            EventoFertilizacionRepository eventoFertilizacionRepository,
            CultivoRepository cultivoRepository,
            TipoEventoRepository tipoEventoRepository,
            CatalogoFertilizanteRepository catalogoFertilizanteRepository) {

        this.eventoCultivoRepository = eventoCultivoRepository;
        this.eventoFertilizacionRepository = eventoFertilizacionRepository;
        this.cultivoRepository = cultivoRepository;
        this.tipoEventoRepository = tipoEventoRepository;
        this.catalogoFertilizanteRepository = catalogoFertilizanteRepository;
    }

    @Transactional
    public EventoFertilizacionResponse registrar(RegistrarEventoFertilizacionRequest request) {

        // 1. Validar que el cultivo exista y esta activo
        Cultivo cultivo = cultivoRepository.findById(request.getCultivoId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "El cultivo no existe."));

        if (!cultivo.getActivo()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "El cultivo no está activo.");
        }

        // 2. Validar el tipo de evento: FERTILIZATION
        TipoEvento tipoEvento = tipoEventoRepository.findById(3L)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.INTERNAL_SERVER_ERROR,
                        "No se encontró el tipo de evento de fertilización."));

        if (!tipoEvento.getActivo() || !Objects.equals(tipoEvento.getCodigo(), "FERTILIZATION")) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "El tipo de evento de fertilización no está disponible.");
        }

        // 3. Validar el fertilizante si se proporcionó
        CatalogoFertilizante fertilizante = null;

        if (request.getFertilizanteId() != null) {
            fertilizante = catalogoFertilizanteRepository.findById(request.getFertilizanteId())
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND, "El fertilizante no existe."));

            if (!Boolean.TRUE.equals(fertilizante.getActivo())) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST, "El fertilizante no está activo.");
            }
        }

        // 4. Validar cantidad y unidad
        if ((request.getCantidad() == null && request.getUnidad() != null)
                || (request.getCantidad() != null && request.getUnidad() == null)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Debes proporcionar tanto la cantidad como la unidad.");
        }

        // 5. Crear el evento general
        EventoCultivo evento = new EventoCultivo();

        evento.setCultivo(cultivo);
        evento.setTipoEvento(tipoEvento);
        evento.setTitulo(request.getTitulo());
        evento.setDescripcion(request.getDescripcion());

        evento = eventoCultivoRepository.save(evento);

        // 6. Crear el detalle de fertilización
        EventoFertilizacion detalle = new EventoFertilizacion();

        detalle.setEvento(evento);
        detalle.setFertilizante(fertilizante);
        detalle.setCantidad(request.getCantidad());
        detalle.setUnidad(request.getUnidad());
        detalle.setNotas(request.getNotas());

        detalle = eventoFertilizacionRepository.save(detalle);

        // 7. Construir la respuesta
        return new EventoFertilizacionResponse(
                detalle.getId(),
                evento.getId(),
                fertilizante != null ? fertilizante.getId() : null,
                fertilizante != null ? fertilizante.getNombre() : null,
                fertilizante != null ? fertilizante.getTipo() : null,
                detalle.getCantidad(),
                detalle.getUnidad(),
                detalle.getNotas()
        );
    }
}