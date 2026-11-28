package com.hortia.dto;

import java.math.BigDecimal;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Min;

import com.hortia.validation.TemperaturasValidas;


@TemperaturasValidas 
public class PlantaRequest {

    @NotBlank(message = "El nombre de la planta es obligatorio")
    @Size(max = 100, message = "El nombre no puede ser superior a 100 caracteres")
    private String nombre;

    @Size(max = 150, message = "El nombre cientifíco no puede superar los 150 caracteres")
    private String nombreCientifico;

    @Size(max = 100, message = "La categoría no puede superar los 100 caracteres")
    private String categoria;

    private String descripcion;

    @Pattern (
        regexp = "facil|media|dificil",
        message = "La dificultad ingresada no coincide. Seleccione: Facil, media o dificil"
        )
    private String dificultad;

    @Size(max = 255, message = "La imagen no puede superar los 255 caracteres")
    private String imagen;

    @Min(value = 0, message = "Los días de germinación no pueden ser negativos duh")
    private Integer diasGerminacion;

    @Min(value = 0, message = "Los días de cosecha no pueden ser negativos")
    private Integer diasCosecha;

    private BigDecimal temperaturaMin;
    private BigDecimal temperaturaMax;

    @Size(max = 150, message = "El riego recomendado no puede superar los 150 caracteres")
    private String riegoRecomendado;

    @Size(max = 100, message = "La luz recomendada no puede superar los 100 caracteres")
    private String luzRecomendada;

    @Size(max = 150, message = "El tipo de suelo no puede superar los 150 caracteres")
    private String tipoSuelo;

    @Size(max = 50, message = "El campo litros no puede superar los 50 caracteres")
    private String litros;

    @Size(max = 150, message = "La temporada no puede superar los 150 caracteres")
    private String temporada;

    @Size(max = 255, message = "La API externa no puede superar los 255 caracteres")
    private String apiExterna;

    public PlantaRequest() {
    }

    // Getters y setters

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
}