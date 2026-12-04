
package com.hortia.dto;

public class TipoEventoResponse {

    private Long id;
    private String codigo;
    private String nombre;
    private Boolean activo;

    public TipoEventoResponse(
            Long id,
            String codigo,
            String nombre,
            Boolean activo) {

        this.id = id;
        this.codigo = codigo;
        this.nombre = nombre;
        this.activo = activo;
    }

    public Long getId() {
        return id;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public Boolean getActivo() {
        return activo;
    }
}
