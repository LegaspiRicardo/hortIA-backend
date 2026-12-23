package com.hortia.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public class RegistrarEventoFertilizacionRequest {

    @NotNull(message = "El ID del cultivo es obligatorio.")
    @Positive(message = "El ID del cultivo debe ser válido.")
    private Long cultivoId;

    @NotBlank(message = "El título del evento es obligatorio.")
    @Size(max = 150, message = "El título no puede superar los 150 caracteres.")
    private String titulo;

    private String descripcion;

    private Long fertilizanteId;

    @Positive(message = "La cantidad debe ser mayor que cero.")
    private BigDecimal cantidad;

    @Size(max = 30, message = "La unidad no puede superar los 30 caracteres.")
    private String unidad;

    private String notas;

    // Getters y setters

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

    public Long getFertilizanteId() {
        return fertilizanteId;
    }

    public void setFertilizanteId(Long fertilizanteId) {
        this.fertilizanteId = fertilizanteId;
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