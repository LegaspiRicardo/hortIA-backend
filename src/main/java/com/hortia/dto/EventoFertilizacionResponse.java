package com.hortia.dto;

import java.math.BigDecimal;

public class EventoFertilizacionResponse {

    private Long id;
    private Long eventoId;
    private Long fertilizanteId;
    private String nombreFertilizante;
    private String tipoFertilizante;
    private BigDecimal cantidad;
    private String unidad;
    private String notas;

    public EventoFertilizacionResponse(
            Long id,
            Long eventoId,
            Long fertilizanteId,
            String nombreFertilizante,
            String tipoFertilizante,
            BigDecimal cantidad,
            String unidad,
            String notas) {

        this.id = id;
        this.eventoId = eventoId;
        this.fertilizanteId = fertilizanteId;
        this.nombreFertilizante = nombreFertilizante;
        this.tipoFertilizante = tipoFertilizante;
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

    public Long getFertilizanteId() {
        return fertilizanteId;
    }

    public String getNombreFertilizante() {
        return nombreFertilizante;
    }

    public String getTipoFertilizante() {
        return tipoFertilizante;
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