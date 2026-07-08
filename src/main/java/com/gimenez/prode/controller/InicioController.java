package com.gimenez.prode.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InicioController {

    @GetMapping("/")
    public String inicio() {
        return "Hola Ezequiel, tu primer servidor Spring Boot funciona!";
    }

}