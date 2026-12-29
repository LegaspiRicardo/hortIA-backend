
package com.hortia.service;

import com.hortia.dto.CultivoRequest;
import com.hortia.dto.CultivoResponse;
import com.hortia.entity.Cultivo;
import com.hortia.entity.EstadoCultivo;
import com.hortia.entity.FotoEvento;
import com.hortia.entity.Planta;
import com.hortia.entity.Usuario;
import com.hortia.repository.CultivoRepository;
import com.hortia.repository.FotoEventoRepository;
import com.hortia.repository.PlantaRepository;
import com.hortia.repository.UsuarioRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class CultivoService {

    private final CultivoRepository cultivoRepository;
    private final UsuarioRepository usuarioRepository;
    private final PlantaRepository plantaRepository;
    private final FotoEventoRepository fotoEventoRepository;

    public CultivoService(
            CultivoRepository cultivoRepository,
            UsuarioRepository usuarioRepository,
            PlantaRepository plantaRepository,
            FotoEventoRepository fotoEventoRepository) {

        this.cultivoRepository = cultivoRepository;
        this.usuarioRepository = usuarioRepository;
        this.plantaRepository = plantaRepository;
        this.fotoEventoRepository = fotoEventoRepository;
    }

    // Registrar un cultivo
    public CultivoResponse registrar(CultivoRequest request) {

        validarFechas(request);

        Usuario usuario = usuarioRepository.findById(request.getUsuarioId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "No se encontró el usuario con ID: " + request.getUsuarioId()
                ));

        Planta planta = plantaRepository.findById(request.getPlantaId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "No se encontró la planta con ID: " + request.getPlantaId()
                ));

        if (!Boolean.TRUE.equals(planta.getActiva())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "No se puede crear un cultivo con una planta inactiva."
            );
        }

        Cultivo cultivo = new Cultivo();

        cultivo.setUsuario(usuario);
        cultivo.setPlanta(planta);
        cultivo.setNombrePersonalizado(request.getNombrePersonalizado());
        cultivo.setFechaSiembra(request.getFechaSiembra());
        cultivo.setFechaEstimadaCosecha(request.getFechaEstimadaCosecha());
        cultivo.setEstado(
                request.getEstado() != null
                        ? request.getEstado()
                        : EstadoCultivo.sembrado
        );
        cultivo.setUbicacion(request.getUbicacion());
        cultivo.setDescripcion(request.getDescripcion());
        cultivo.setActivo(true);

        Cultivo cultivoGuardado = cultivoRepository.save(cultivo);

        return convertirAResponse(cultivoGuardado);
    }

    // Obtener cultivos activos de un usuario
    @Transactional(readOnly = true)
    public List<CultivoResponse> obtenerPorUsuario(Long usuarioId) {

        if (!usuarioRepository.existsById(usuarioId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No se encontró el usuario con ID: " + usuarioId
            );
        }

        return cultivoRepository.findByUsuario_IdAndActivoTrue(usuarioId)
                .stream()
                .map(this::convertirAResponse)
                .toList();
    }

    // Obtener un cultivo por ID
    @Transactional(readOnly = true)
    public CultivoResponse obtenerPorId(Long id) {

        Cultivo cultivo = buscarCultivoActivo(id);

        return convertirAResponse(cultivo);
    }

    // Actualizar un cultivo
    public CultivoResponse actualizar(Long id, CultivoRequest request) {

        validarFechas(request);

        Cultivo cultivo = buscarCultivoActivo(id);

        Usuario usuario = usuarioRepository.findById(request.getUsuarioId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "No se encontró el usuario con ID: " + request.getUsuarioId()
                ));

        Planta planta = plantaRepository.findById(request.getPlantaId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "No se encontró la planta con ID: " + request.getPlantaId()
                ));

        if (!Boolean.TRUE.equals(planta.getActiva())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "No se puede asignar una planta inactiva al cultivo."
            );
        }

        cultivo.setUsuario(usuario);
        cultivo.setPlanta(planta);
        cultivo.setNombrePersonalizado(request.getNombrePersonalizado());
        cultivo.setFechaSiembra(request.getFechaSiembra());
        cultivo.setFechaEstimadaCosecha(request.getFechaEstimadaCosecha());
        cultivo.setEstado(
                request.getEstado() != null
                        ? request.getEstado()
                        : cultivo.getEstado()
        );
        cultivo.setUbicacion(request.getUbicacion());
        cultivo.setDescripcion(request.getDescripcion());

        if (cultivo.getEstado() == EstadoCultivo.finalizado) {
            cultivo.setFechaFinalizacion(LocalDate.now());
        } else {
            cultivo.setFechaFinalizacion(null);
        }

        Cultivo cultivoActualizado = cultivoRepository.save(cultivo);

        return convertirAResponse(cultivoActualizado);
    }

    // Eliminación lógica
    public void eliminar(Long id) {

        Cultivo cultivo = buscarCultivoActivo(id);

        cultivo.setActivo(false);

        cultivoRepository.save(cultivo);
    }

    // Seleccionar fotografía principal
    public CultivoResponse seleccionarFotoPrincipal(Long cultivoId, Long fotoId) {

        Cultivo cultivo = buscarCultivoActivo(cultivoId);

        FotoEvento foto = fotoEventoRepository
                .findByIdAndEvento_Cultivo_Id(fotoId, cultivoId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "La fotografía no existe o no pertenece a este cultivo."
                ));

        cultivo.setFotoPrincipal(foto);

        Cultivo cultivoActualizado = cultivoRepository.save(cultivo);

        return convertirAResponse(cultivoActualizado);
    }

    // Quitar fotografía principal
    public CultivoResponse quitarFotoPrincipal(Long cultivoId) {

        Cultivo cultivo = buscarCultivoActivo(cultivoId);

        cultivo.setFotoPrincipal(null);

        Cultivo cultivoActualizado = cultivoRepository.save(cultivo);

        return convertirAResponse(cultivoActualizado);
    }

    // Buscar cultivo y comprobar que esté activo
    private Cultivo buscarCultivoActivo(Long id) {

        Cultivo cultivo = cultivoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "No se encontró el cultivo con ID: " + id
                ));

        if (!Boolean.TRUE.equals(cultivo.getActivo())) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "El cultivo con ID " + id + " está inactivo."
            );
        }

        return cultivo;
    }

    // Validar coherencia de fechas
    private void validarFechas(CultivoRequest request) {

        if (request.getFechaSiembra() != null
                && request.getFechaEstimadaCosecha() != null
                && request.getFechaEstimadaCosecha()
                        .isBefore(request.getFechaSiembra())) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La fecha estimada de cosecha no puede ser anterior a la fecha de siembra."
            );
        }
    }

    // Convertir entidad a DTO de respuesta
    private CultivoResponse convertirAResponse(Cultivo cultivo) {

        FotoEvento fotoPrincipal = cultivo.getFotoPrincipal();

        return new CultivoResponse(
                cultivo.getId(),
                cultivo.getUsuario().getId(),
                cultivo.getPlanta().getId(),
                cultivo.getPlanta().getNombre(),
                cultivo.getNombrePersonalizado(),
                cultivo.getFechaSiembra(),
                cultivo.getFechaEstimadaCosecha(),
                cultivo.getEstado(),
                cultivo.getUbicacion(),
                cultivo.getDescripcion(),
                cultivo.getActivo(),
                cultivo.getFechaCreacion(),
                cultivo.getFechaActualizacion(),
                cultivo.getFechaFinalizacion(),
                fotoPrincipal != null ? fotoPrincipal.getId() : null,
                fotoPrincipal != null ? fotoPrincipal.getImagen() : null,
                fotoPrincipal != null ? fotoPrincipal.getMiniatura() : null
        );
    }






}
