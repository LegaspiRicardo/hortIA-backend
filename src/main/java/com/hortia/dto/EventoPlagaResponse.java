package com.hortia.dto;

import java.math.BigDecimal;

public class EventoPlagaResponse {

    private Long id;
    private Long eventoId;
    private Long plagaId;
    private String nombrePlaga;
    private String nombreCientifico;
    private Boolean tratamientoAplicado;
    private String tratamiento;
    private BigDecimal cantidad;
    private String unidad;
    private String notas;

    public EventoPlagaResponse(
            Long id,
            Long eventoId,
            Long plagaId,
            String nombrePlaga,
            String nombreCientifico,
            Boolean tratamientoAplicado,
            String tratamiento,
            BigDecimal cantidad,
            String unidad,
            String notas) {

        this.id = id;
        this.eventoId = eventoId;
        this.plagaId = plagaId;
        this.nombrePlaga = nombrePlaga;
        this.nombreCientifico = nombreCientifico;
        this.tratamientoAplicado = tratamientoAplicado;
        this.tratamiento = tratamiento;
        this.cantidad = cantidad;
        this.unidad = unidad;
        this.notas = notas;
    }

    public Long getId() {
        return id;
    }

    public Long getEventoId() {
        return eventoId;
    }

    public Long getPlagaId() {
        return plagaId;
    }

    public String getNombrePlaga() {
        return nombrePlaga;
    }

    public String getNombreCientifico() {
        return nombreCientifico;
    }

    public Boolean getTratamientoAplicado() {
        return tratamientoAplicado;
    }

    public String getTratamiento() {
        return tratamiento;
    }

    public BigDecimal getCantidad() {
        return cantidad;
    }

    public String getUnidad() {
        return unidad;
    }

    public String getNotas() {
        return notas;
    }
}