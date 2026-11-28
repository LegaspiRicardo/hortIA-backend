
package com.hortia.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "catalogo_plantas")
public class Planta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    @Column(name = "nombre_cientifico")
    private String nombreCientifico;

    private String categoria;

    private String descripcion;

    private String dificultad;

    private String imagen;

    @Column(name = "dias_germinacion")
    private Integer diasGerminacion;

    @Column(name = "dias_cosecha")
    private Integer diasCosecha;

    @Column(name = "temperatura_min")
    private BigDecimal temperaturaMin;

    @Column(name = "temperatura_max")
    private BigDecimal temperaturaMax;

    @Column(name = "riego_recomendado")
    private String riegoRecomendado;

    @Column(name = "luz_recomendada")
    private String luzRecomendada;

    @Column(name = "tipo_suelo")
    private String tipoSuelo;

    private String litros;

    private String temporada;

    @Column(name = "api_externa")
    private String apiExterna;

    private Boolean activa;

    @Column(name = "fecha_creacion", insertable = false, updatable = false)
    private LocalDateTime fechaCreacion;

    @Column(name = "fecha_actualizacion", insertable = false, updatable = false)
    private LocalDateTime fechaActualizacion;

    // Constructor vacío 
    public Planta() {
    }

    // Getters y Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNombreCientifico() {
        return nombreCientifico;
    }

    public void setNombreCientifico(String nombreCientifico) {
        this.nombreCientifico = nombreCientifico;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDificultad() {
        return dificultad;
    }

    public void setDificultad(String dificultad) {
        this.dificultad = dificultad;
    }

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }

    public Integer getDiasGerminacion() {
        return diasGerminacion;
    }

    public void setDiasGerminacion(Integer diasGerminacion) {
        this.diasGerminacion = diasGerminacion;
    }

    public Integer getDiasCosecha() {
        return diasCosecha;
    }

    public void setDiasCosecha(Integer diasCosecha) {
        this.diasCosecha = diasCosecha;
    }

    public BigDecimal getTemperaturaMin() {
        return temperaturaMin;
    }

    public void setTemperaturaMin(BigDecimal temperaturaMin) {
        this.temperaturaMin = temperaturaMin;
    }

    public BigDecimal getTemperaturaMax() {
        return temperaturaMax;
    }

    public void setTemperaturaMax(BigDecimal temperaturaMax) {
        this.temperaturaMax = temperaturaMax;
    }

    public String getRiegoRecomendado() {
        return riegoRecomendado;
    }

    public void setRiegoRecomendado(String riegoRecomendado) {
        this.riegoRecomendado = riegoRecomendado;
    }

    public String getLuzRecomendada() {
        return luzRecomendada;
    }

    public void setLuzRecomendada(String luzRecomendada) {
        this.luzRecomendada = luzRecomendada;
    }

    public String getTipoSuelo() {
        return tipoSuelo;
    }

    public void setTipoSuelo(String tipoSuelo) {
        this.tipoSuelo = tipoSuelo;
    }

    public String getLitros() {
        return litros;
    }

    public void setLitros(String litros) {
        this.litros = litros;
    }

    public String getTemporada() {
        return temporada;
    }

    public void setTemporada(String temporada) {
        this.temporada = temporada;
    }

    public String getApiExterna() {
        return apiExterna;
    }

    public void setApiExterna(String apiExterna) {
        this.apiExterna = apiExterna;
    }

    public Boolean getActiva() {
        return activa;
    }

    public void setActiva(Boolean activa) {
        this.activa = activa;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public LocalDateTime getFechaActualizacion() {
        return fechaActualizacion;
    }

    public void setFechaActualizacion(LocalDateTime fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }
}
