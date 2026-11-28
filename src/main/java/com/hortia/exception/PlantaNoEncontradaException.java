package com.hortia.exception;

public class PlantaNoEncontradaException extends RuntimeException {

    public PlantaNoEncontradaException(String mensaje) {
        super(mensaje);
    }
}