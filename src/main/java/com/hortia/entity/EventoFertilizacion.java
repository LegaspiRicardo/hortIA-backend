package com.hortia.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "eventos_fertilizacion")
public class EventoFertilizacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "evento_id", nullable = false, unique = true)
    private EventoCultivo evento;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fertilizante_id")
    private CatalogoFertilizante fertilizante;

    private BigDecimal cantidad;

    private String unidad;

    private String notas;

    public Long getId() {
        return id;
    }

    public EventoCultivo getEvento() {
        return evento;
    }

    public void setEvento(EventoCultivo evento) {
        this.evento = evento;
    }

    public CatalogoFertilizante getFertilizante() {
        return fertilizante;
    }

    public void setFertilizante(CatalogoFertilizante fertilizante) {
        this.fertilizante = fertilizante;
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