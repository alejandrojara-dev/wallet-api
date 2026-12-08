package com.davidjara.wallet.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController          // "esta clase atiende peticiones HTTP y responde JSON"
@RequestMapping("/api")  // todas sus rutas empiezan con /api
public class HealthController {

    @GetMapping("/ping") // cuando llegue un GET a /api/ping...
    public Map<String, String> ping() {
        return Map.of("status", "ok", "app", "wallet");  // ...responde esto
    }

    @GetMapping("/saludo/{nombre}")
    public Map<String, String> saludo(@PathVariable String nombre){
        String text = "Hola " + nombre + " bienvenido a tu wallet";
        return Map.of("mensaje", text);
    }

}