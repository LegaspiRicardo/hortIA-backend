
package com.hortia.service;

import com.hortia.dto.EventoCultivoRequest;
import com.hortia.dto.EventoCultivoResponse;
import com.hortia.entity.Cultivo;
import com.hortia.entity.EventoCultivo;
import com.hortia.entity.TipoEvento;
import com.hortia.repository.CultivoRepository;
import com.hortia.repository.EventoCultivoRepository;
import com.hortia.repository.TipoEventoRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional
public class EventoCultivoService {

        private final EventoCultivoRepository eventoCultivoRepository;
        private final CultivoRepository cultivoRepository;
        private final TipoEventoRepository tipoEventoRepository;

        public EventoCultivoService(
                        EventoCultivoRepository eventoCultivoRepository,
                        CultivoRepository cultivoRepository,
                        TipoEventoRepository tipoEventoRepository) {

                this.eventoCultivoRepository = eventoCultivoRepository;
                this.cultivoRepository = cultivoRepository;
                this.tipoEventoRepository = tipoEventoRepository;
        }

        // Registrar un evento
        public EventoCultivoResponse registrar(EventoCultivoRequest request) {

                Cultivo cultivo = cultivoRepository.findById(request.getCultivoId())
                                .orElseThrow(() -> new ResponseStatusException(
                                                HttpStatus.NOT_FOUND,
                                                "No se encontró el cultivo con ID: " + request.getCultivoId()));

                if (!Boolean.TRUE.equals(cultivo.getActivo())) {
                        throw new ResponseStatusException(
                                        HttpStatus.BAD_REQUEST,
                                        "No se pueden registrar eventos en un cultivo inactivo.");
                }

                TipoEvento tipoEvento = tipoEventoRepository.findById(request.getTipoEventoId())
                                .orElseThrow(() -> new ResponseStatusException(
                                                HttpStatus.NOT_FOUND,
                                                "No se encontró el tipo de evento con ID: "
                                                                + request.getTipoEventoId()));

                if (!Boolean.TRUE.equals(tipoEvento.getActivo())) {
                        throw new ResponseStatusException(
                                        HttpStatus.BAD_REQUEST,
                                        "El tipo de evento seleccionado está inactivo.");
                }

                EventoCultivo evento = new EventoCultivo();

                evento.setCultivo(cultivo);
                evento.setTipoEvento(tipoEvento);
                evento.setTitulo(request.getTitulo());
                evento.setDescripcion(request.getDescripcion());

                EventoCultivo eventoGuardado = eventoCultivoRepository.save(evento);

                return convertirAResponse(eventoGuardado);
        }

        // Consultar los eventos de un cultivo
        @Transactional(readOnly = true)
        public List<EventoCultivoResponse> obtenerPorCultivo(Long cultivoId) {

                Cultivo cultivo = cultivoRepository.findById(cultivoId)
                                .orElseThrow(() -> new ResponseStatusException(
                                                HttpStatus.NOT_FOUND,
                                                "No se encontró el cultivo con ID: " + cultivoId));

                if (!Boolean.TRUE.equals(cultivo.getActivo())) {
                        throw new ResponseStatusException(
                                        HttpStatus.NOT_FOUND,
                                        "El cultivo con ID " + cultivoId + " está inactivo.");
                }

                return eventoCultivoRepository
                                .findByCultivo_IdOrderByFechaEventoDesc(cultivoId)
                                .stream()
                                .map(this::convertirAResponse)
                                .toList();
        }

        // Consultar un evento por ID
        @Transactional(readOnly = true)
        public EventoCultivoResponse obtenerPorId(Long id) {

                EventoCultivo evento = eventoCultivoRepository.findById(id)
                                .orElseThrow(() -> new ResponseStatusException(
                                                HttpStatus.NOT_FOUND,
                                                "No se encontró el evento con ID: " + id));

                if (!Boolean.TRUE.equals(evento.getCultivo().getActivo())) {
                        throw new ResponseStatusException(
                                        HttpStatus.NOT_FOUND,
                                        "El cultivo asociado a este evento está inactivo.");
                }

                return convertirAResponse(evento);
        }

        // Actualizar un evento
        public EventoCultivoResponse actualizar(Long id, EventoCultivoRequest request) {

                EventoCultivo evento = eventoCultivoRepository.findById(id)
                                .orElseThrow(() -> new ResponseStatusException(
                                                HttpStatus.NOT_FOUND,
                                                "No se encontró el evento con ID: " + id));

                Cultivo cultivo = cultivoRepository.findById(request.getCultivoId())
                                .orElseThrow(() -> new ResponseStatusException(
                                                HttpStatus.NOT_FOUND,
                                                "No se encontró el cultivo con ID: " + request.getCultivoId()));

                if (!Boolean.TRUE.equals(cultivo.getActivo())) {
                        throw new ResponseStatusException(
                                        HttpStatus.BAD_REQUEST,
                                        "No se puede asignar un evento a un cultivo inactivo.");
                }

                TipoEvento tipoEvento = tipoEventoRepository.findById(request.getTipoEventoId())
                                .orElseThrow(() -> new ResponseStatusException(
                                                HttpStatus.NOT_FOUND,
                                                "No se encontró el tipo de evento con ID: "
                                                                + request.getTipoEventoId()));

                if (!Boolean.TRUE.equals(tipoEvento.getActivo())) {
                        throw new ResponseStatusException(
                                        HttpStatus.BAD_REQUEST,
                                        "El tipo de evento seleccionado está inactivo.");
                }

                evento.setCultivo(cultivo);
                evento.setTipoEvento(tipoEvento);
                evento.setTitulo(request.getTitulo());
                evento.setDescripcion(request.getDescripcion());

                EventoCultivo eventoActualizado = eventoCultivoRepository.save(evento);

                return convertirAResponse(eventoActualizado);
        }

        // Eliminar un evento físicamente
        public void eliminar(Long id) {

                EventoCultivo evento = eventoCultivoRepository.findById(id)
                                .orElseThrow(() -> new ResponseStatusException(
                                                HttpStatus.NOT_FOUND,
                                                "No se encontró el evento con ID: " + id));

                eventoCultivoRepository.delete(evento);
        }

        // Convertir entidad a DTO de respuesta
        private EventoCultivoResponse convertirAResponse(EventoCultivo evento) {

                return new EventoCultivoResponse(
                                evento.getId(),
                                evento.getCultivo().getId(),
                                evento.getTipoEvento().getId(),
                                evento.getTipoEvento().getCodigo(),
                                evento.getTipoEvento().getNombre(),
                                evento.getTitulo(),
                                evento.getDescripcion(),
                                evento.getFechaEvento(),
                                evento.getFechaCreacion());
        }
}
