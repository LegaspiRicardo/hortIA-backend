package com.hortia.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "fotos_evento")
public class FotoEvento{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "evento_id", nullable = false)
    private EventoCultivo evento;


    @Column(nullable = false, length = 1000)
    private String imagen;

    @Column(length = 500)
    private String miniatura;

    @Column(name = "public_id", length = 255)
    private String publicId;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    @Column(insertable = false, updatable = false)
    private LocalDateTime fecha;

    public FotoEvento() {
    }


    // Getters y setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public EventoCultivo getEvento() {
        return evento;
    }

    public void setEvento(EventoCultivo evento) {
        this.evento = evento;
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

    public String getPublicId() {
        return publicId;
    }

    public void setPublicId(String publicId) {
        this.publicId = publicId;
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