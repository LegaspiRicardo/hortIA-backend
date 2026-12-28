
package com.hortia.dto;

import com.hortia.entity.EstadoCultivo;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class CultivoResponse {

    private Long id;
    private Long usuarioId;
    private Long plantaId;
    private String nombrePlanta;
    private String nombrePersonalizado;
    private LocalDate fechaSiembra;
    private LocalDate fechaEstimadaCosecha;
    private EstadoCultivo estado;
    private String ubicacion;
    private String descripcion;
    private Boolean activo;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaActualizacion;
    private LocalDate fechaFinalizacion;
    private Long fotoPrincipalId;
    private String imagenPrincipal;
    private String miniaturaPrincipal;

    public CultivoResponse(
            Long id,
            Long usuarioId,
            Long plantaId,
            String nombrePlanta,
            String nombrePersonalizado,
            LocalDate fechaSiembra,
            LocalDate fechaEstimadaCosecha,
            EstadoCultivo estado,
            String ubicacion,
            String descripcion,
            Boolean activo,
            LocalDateTime fechaCreacion,
            LocalDateTime fechaActualizacion,
            LocalDate fechaFinalizacion,
            Long fotoPrincipalId,
            String imagenPrincipal,
            String miniaturaPrincipal
    ) {
        this.id = id;
        this.usuarioId = usuarioId;
        this.plantaId = plantaId;
        this.nombrePlanta = nombrePlanta;
        this.nombrePersonalizado = nombrePersonalizado;
        this.fechaSiembra = fechaSiembra;
        this.fechaEstimadaCosecha = fechaEstimadaCosecha;
        this.estado = estado;
        this.ubicacion = ubicacion;
        this.descripcion = descripcion;
        this.activo = activo;
        this.fechaCreacion = fechaCreacion;
        this.fechaActualizacion = fechaActualizacion;
        this.fechaFinalizacion = fechaFinalizacion;
        this.fotoPrincipalId = fotoPrincipalId;
        this.imagenPrincipal = imagenPrincipal;
        this.miniaturaPrincipal = miniaturaPrincipal;
    }

    // Getters

    public Long getId() {
        return id;
    }

    public Long getUsuarioId() {
        return usuarioId;
    }

    public Long getPlantaId() {
        return plantaId;
    }

    public String getNombrePlanta() {
        return nombrePlanta;
    }

    public String getNombrePersonalizado() {
        return nombrePersonalizado;
    }

    public LocalDate getFechaSiembra() {
        return fechaSiembra;
    }

    public LocalDate getFechaEstimadaCosecha() {
        return fechaEstimadaCosecha;
    }

    public EstadoCultivo getEstado() {
        return estado;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public Boolean getActivo() {
        return activo;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public LocalDateTime getFechaActualizacion() {
        return fechaActualizacion;
    }

    public LocalDate getFechaFinalizacion() {
        return fechaFinalizacion;
    }

    public Long getFotoPrincipalId() {
        return fotoPrincipalId;
    }

    public String getImagenPrincipal() {
        return imagenPrincipal;
    }

    public String getMiniaturaPrincipal() {
        return miniaturaPrincipal;
    }
}
