
package com.hortia.service;

import com.cloudinary.Cloudinary;
import com.cloudinary.Transformation;
import com.cloudinary.utils.ObjectUtils;
import com.hortia.dto.FotoEventoResponse;
import com.hortia.entity.Cultivo;
import com.hortia.entity.EventoCultivo;
import com.hortia.entity.FotoEvento;
import com.hortia.repository.CultivoRepository;
import com.hortia.repository.EventoCultivoRepository;
import com.hortia.repository.FotoEventoRepository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@Service
public class FotoEventoService {

    private final Cloudinary cloudinary;
    private final FotoEventoRepository fotoEventoRepository;
    private final EventoCultivoRepository eventoCultivoRepository;
    private final CultivoRepository cultivoRepository;

    @PersistenceContext
    private EntityManager entityManager;

    public FotoEventoService(
            Cloudinary cloudinary,
            FotoEventoRepository fotoEventoRepository,
            EventoCultivoRepository eventoCultivoRepository,
            CultivoRepository cultivoRepository) {

        this.cloudinary = cloudinary;
        this.fotoEventoRepository = fotoEventoRepository;
        this.eventoCultivoRepository = eventoCultivoRepository;
        this.cultivoRepository = cultivoRepository;
    }

    // =====================================================
    // SUBIR FOTOGRAFÍA
    // =====================================================

    @Transactional
    public FotoEventoResponse subirFoto(
            Long eventoId,
            MultipartFile archivo,
            String descripcion) throws IOException {

        if (archivo == null || archivo.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Debes seleccionar una fotografía."
            );
        }

        String tipoContenido = archivo.getContentType();

        if (tipoContenido == null || !tipoContenido.startsWith("image/")) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El archivo debe ser una imagen."
            );
        }

        EventoCultivo evento = eventoCultivoRepository.findById(eventoId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "El evento de cultivo no existe."
                ));

        // Subir imagen original a Cloudinary

        Map<?, ?> resultado = cloudinary.uploader().upload(
                archivo.getBytes(),
                ObjectUtils.asMap(
                        "folder", "hortia/fotos",
                        "resource_type", "image"
                )
        );

        String publicId = resultado.get("public_id").toString();

        // URL optimizada

        String imagen = cloudinary.url()
                .secure(true)
                .transformation(
                        new Transformation()
                                .width(2000)
                                .height(2000)
                                .crop("limit")
                                .quality("auto")
                                .fetchFormat("auto")
                )
                .generate(publicId);

        // URL de miniatura

        String miniatura = cloudinary.url()
                .secure(true)
                .transformation(
                        new Transformation()
                                .width(300)
                                .height(300)
                                .crop("fill")
                                .gravity("auto")
                                .quality("auto")
                                .fetchFormat("auto")
                )
                .generate(publicId);

        // Guardar información en MySQL

        FotoEvento foto = new FotoEvento();

        foto.setEvento(evento);
        foto.setImagen(imagen);
        foto.setMiniatura(miniatura);
        foto.setPublicId(publicId);
        foto.setDescripcion(descripcion);

        FotoEvento guardada = fotoEventoRepository.saveAndFlush(foto);

        entityManager.refresh(guardada);

        return convertirResponse(guardada);
    }

    // =====================================================
    // CONSULTAR FOTOGRAFÍAS DE UN EVENTO
    // =====================================================

    @Transactional(readOnly = true)
    public List<FotoEventoResponse> listarFotos(Long eventoId) {

        if (!eventoCultivoRepository.existsById(eventoId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "El evento de cultivo no existe."
            );
        }

        return fotoEventoRepository
                .findByEvento_IdOrderByFechaDesc(eventoId)
                .stream()
                .map(this::convertirResponse)
                .toList();
    }

    // =====================================================
    // ELIMINAR FOTOGRAFÍA Y EVENTO ASOCIADO
    // =====================================================

    @Transactional
    public void eliminarFoto(Long fotoId) throws IOException {

        // Buscar fotografía

        FotoEvento foto = fotoEventoRepository.findById(fotoId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "La fotografía no existe."
                ));

        // Obtener evento y cultivo relacionados

        EventoCultivo evento = foto.getEvento();
        Cultivo cultivo = evento.getCultivo();

        // Si es la fotografía principal, quitar la referencia

        if (cultivo.getFotoPrincipal() != null &&
                cultivo.getFotoPrincipal().getId().equals(fotoId)) {

            cultivo.setFotoPrincipal(null);
            cultivoRepository.saveAndFlush(cultivo);
        }

        // Eliminar imagen de Cloudinary

        Map<?, ?> resultado = cloudinary.uploader().destroy(
                foto.getPublicId(),
                ObjectUtils.emptyMap()
        );

        String estado = resultado.get("result").toString();

        if (!estado.equals("ok") && !estado.equals("not found")) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "No fue posible eliminar la fotografía de Cloudinary."
            );
        }

        // Eliminar registro de fotografía

        fotoEventoRepository.delete(foto);
        fotoEventoRepository.flush();

        // Eliminar evento fotográfico asociado

        eventoCultivoRepository.delete(evento);
        eventoCultivoRepository.flush();

    }

    // =====================================================
    // CONVERTIR ENTIDAD A DTO
    // =====================================================

    private FotoEventoResponse convertirResponse(FotoEvento foto) {

        return new FotoEventoResponse(
                foto.getId(),
                foto.getEvento().getId(),
                foto.getImagen(),
                foto.getMiniatura(),
                foto.getDescripcion(),
                foto.getFecha()
        );
    }
}
