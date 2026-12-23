package com.hortia.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class RegistrarEventoPlagaRequest {

    // Datos generales del evento
    @NotNull(message = "El ID del cultivo es obligatorio.")
    @Positive(message = "El ID del cultivo debe ser positivo.")
    private Long cultivoId;

    @NotBlank(message = "El título es obligatorio.")
    @Size(max = 150, message = "El título no puede superar los 150 caracteres.")
    private String titulo;

    private String descripcion;

    // Datos específicos de la plaga
    @NotNull(message = "El ID de la plaga es obligatorio.")
    @Positive(message = "El ID de la plaga debe ser positivo.")
    private Long plagaId;

    @NotNull(message = "Debes indicar si aplicaste un tratamiento.")
    private Boolean tratamientoAplicado;

    @Size(max = 150, message = "El tratamiento no puede superar los 150 caracteres.")
    private String tratamiento;

    @DecimalMin(value = "0.01", message = "La cantidad debe ser mayor que cero.")
    private BigDecimal cantidad;

    @Size(max = 30, message = "La unidad no puede superar los 30 caracteres.")
    private String unidad;

    private String notas;

    public Long getCultivoId() {
        return cultivoId;
    }

    public void setCultivoId(Long cultivoId) {
        this.cultivoId = cultivoId;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Long getPlagaId() {
        return plagaId;
    }

    public void setPlagaId(Long plagaId) {
        this.plagaId = plagaId;
    }

    public Boolean getTratamientoAplicado() {
        return tratamientoAplicado;
    }

    public void setTratamientoAplicado(Boolean tratamientoAplicado) {
        this.tratamientoAplicado = tratamientoAplicado;
    }

    public String getTratamiento() {
        return tratamiento;
    }

    public void setTratamiento(String tratamiento) {
        this.tratamiento = tratamiento;
    }

    public BigDecimal getCantidad() {
        return cantidad;
    }

    public void setCantidad(BigDecimal cantidad) {
        this.cantidad = cantidad;
    }

    public String getUnidad() {
        return unidad;
    }

    public void setUnidad(String unidad) {
        this.unidad = unidad;
    }

    public String getNotas() {
        return notas;
    }

    public void setNotas(String notas) {
        this.notas = notas;
    }
}