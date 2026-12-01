
package com.hortia.dto;

import java.time.LocalDateTime;

public class EventoCultivoResponse {

    private Long id;
    private Long cultivoId;
    private Long tipoEventoId;
    private String codigoTipoEvento;
    private String nombreTipoEvento;
    private String titulo;
    private String descripcion;
    private LocalDateTime fechaEvento;
    private LocalDateTime fechaCreacion;

    public EventoCultivoResponse(
            Long id,
            Long cultivoId,
            Long tipoEventoId,
            String codigoTipoEvento,
            String nombreTipoEvento,
            String titulo,
            String descripcion,
            LocalDateTime fechaEvento,
            LocalDateTime fechaCreacion) {

        this.id = id;
        this.cultivoId = cultivoId;
        this.tipoEventoId = tipoEventoId;
        this.codigoTipoEvento = codigoTipoEvento;
        this.nombreTipoEvento = nombreTipoEvento;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.fechaEvento = fechaEvento;
        this.fechaCreacion = fechaCreacion;
    }

    public Long getId() {
        return id;
    }

    public Long getCultivoId() {
        return cultivoId;
    }

    public Long getTipoEventoId() {
        return tipoEventoId;
    }

    public String getCodigoTipoEvento() {
        return codigoTipoEvento;
    }

    public String getNombreTipoEvento() {
        return nombreTipoEvento;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public LocalDateTime getFechaEvento() {
        return fechaEvento;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }
}
