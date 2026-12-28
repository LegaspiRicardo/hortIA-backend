
package com.hortia.dto;

import java.time.LocalDateTime;

public class FotoEventoResponse {

    private Long id;
    private Long eventoId;
    private String imagen;
    private String miniatura;
    private String descripcion;
    private LocalDateTime fecha;

    public FotoEventoResponse() {
    }

    public FotoEventoResponse(
            Long id,
            Long eventoId,
            String imagen,
            String miniatura,
            String descripcion,
            LocalDateTime fecha) {

        this.id = id;
        this.eventoId = eventoId;
        this.imagen = imagen;
        this.miniatura = miniatura;
        this.descripcion = descripcion;
        this.fecha = fecha;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getEventoId() {
        return eventoId;
    }

    public void setEventoId(Long eventoId) {
        this.eventoId = eventoId;
    }

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }

    public String getMiniatura() {
        return miniatura;
    }

    public void setMiniatura(String miniatura) {
        this.miniatura = miniatura;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }
}
