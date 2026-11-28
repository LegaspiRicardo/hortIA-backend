
package com.hortia.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class InicioController {

    @GetMapping("/inicio")
    public String inicio() {
        return "¡Bienvenido a la API de Hortia!";
    }
}
