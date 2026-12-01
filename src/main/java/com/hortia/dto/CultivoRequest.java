
package com.hortia.dto;

import com.hortia.entity.EstadoCultivo;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class CultivoRequest {

    @NotNull(message = "El ID del usuario es obligatorio.")
    @Positive(message = "El ID del usuario debe ser mayor que cero.")
    private Long usuarioId;

    @NotNull(message = "El ID de la planta es obligatorio.")
    @Positive(message = "El ID de la planta debe ser mayor que cero.")
    private Long plantaId;

    @Size(max = 100, message = "El nombre personalizado no puede superar los 100 caracteres.")
    private String nombrePersonalizado;

    @NotNull(message = "La fecha de siembra es obligatoria.")
    @PastOrPresent(message = "La fecha de siembra no puede ser futura.")
    private LocalDate fechaSiembra;

    private LocalDate fechaEstimadaCosecha;

    private EstadoCultivo estado;

    @Size(max = 100, message = "La ubicación no puede superar los 100 caracteres.")
    private String ubicacion;

    private String descripcion;

    // Getters y setters

    public Long getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(Long usuarioId) {
        this.usuarioId = usuarioId;
    }

    public Long getPlantaId() {
        return plantaId;
    }

    public void setPlantaId(Long plantaId) {
        this.plantaId = plantaId;
    }

    public String getNombrePersonalizado() {
        return nombrePersonalizado;
    }

    public void setNombrePersonalizado(String nombrePersonalizado) {
        this.nombrePersonalizado = nombrePersonalizado;
    }

    public LocalDate getFechaSiembra() {
        return fechaSiembra;
    }

    public void setFechaSiembra(LocalDate fechaSiembra) {
        this.fechaSiembra = fechaSiembra;
    }

    public LocalDate getFechaEstimadaCosecha() {
        return fechaEstimadaCosecha;
    }

    public void setFechaEstimadaCosecha(LocalDate fechaEstimadaCosecha) {
        this.fechaEstimadaCosecha = fechaEstimadaCosecha;
    }

    public EstadoCultivo getEstado() {
        return estado;
    }

    public void setEstado(EstadoCultivo estado) {
        this.estado = estado;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}
