package com.hortia.validation;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import java.util.Set;

@Component
public class PaginacionValidator {

    private static final Set<String> CAMPOS_ORDENAMIENTO = Set.of(
            "id",
            "nombre",
            "categoria",
            "dificultad",
            "diasGerminacion",
            "diasCosecha",
            "temperaturaMin",
            "temperaturaMax"
    );

    public void validarParametroNumerico(
            HttpServletRequest request,
            String parametro) {

        String valor = request.getParameter(parametro);

        if (valor == null) {
            return;
        }

        int numero;

        try {
            numero = Integer.parseInt(valor);
        } catch (NumberFormatException ex) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El parámetro '" + parametro + "' debe ser un número entero."
            );
        }

        if (numero < 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El parámetro '" + parametro + "' no puede ser negativo."
            );
        }

        if (parametro.equals("size") && numero == 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El tamaño de página debe ser mayor que cero."
            );
        }
    }

    public void validarOrdenamiento(HttpServletRequest request) {

        String[] ordenamientos = request.getParameterValues("sort");

        if (ordenamientos == null) {
            return;
        }

        for (String ordenamiento : ordenamientos) {

            String[] partes = ordenamiento.split(",");

            String campo = partes[0];

            if (!CAMPOS_ORDENAMIENTO.contains(campo)) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "No se permite ordenar por el campo: " + campo
                );
            }

            if (partes.length > 2) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "El formato de ordenamiento es inválido."
                );
            }

            if (partes.length == 2
                    && !partes[1].equalsIgnoreCase("asc")
                    && !partes[1].equalsIgnoreCase("desc")) {

                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "La dirección debe ser asc o desc."
                );
            }
        }
    }
}