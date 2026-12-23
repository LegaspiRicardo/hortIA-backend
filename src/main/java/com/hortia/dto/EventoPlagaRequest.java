package com.hortia.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.DecimalMin;

import java.math.BigDecimal;

public class EventoPlagaRequest {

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