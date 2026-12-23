package com.hortia.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "eventos_plaga")
public class EventoPlaga {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "evento_id", nullable = false, unique = true)
    private EventoCultivo evento;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "plaga_id", nullable = false)
    private CatalogoPlaga plaga;

    @Column(name = "tratamiento_aplicado", nullable = false)
    private Boolean tratamientoAplicado = false;

    @Column(length = 150)
    private String tratamiento;

    @Column(precision = 10, scale = 2)
    private BigDecimal cantidad;

    @Column(length = 30)
    private String unidad;

    @Column(columnDefinition = "TEXT")
    private String notas;

    public EventoPlaga() {
    }

    public Long getId() {
        return id;
    }

    public EventoCultivo getEvento() {
        return evento;
    }

    public void setEvento(EventoCultivo evento) {
        this.evento = evento;
    }

    public CatalogoPlaga getPlaga() {
        return plaga;
    }

    public void setPlaga(CatalogoPlaga plaga) {
        this.plaga = plaga;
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