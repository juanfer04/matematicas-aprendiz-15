package co.sena.adso.sucesiones.controller;

import co.sena.adso.sucesiones.dto.*;
import co.sena.adso.sucesiones.service.SucesionesService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/sucesiones")
public class SucesionesController {

    private final SucesionesService service;

    public SucesionesController(SucesionesService service) {
        this.service = service;
    }

    @PostMapping("/aritmetica")
    public SucesionResponse aritmetica(
            @RequestBody AritmeticaRequest datos) {

        return service.aritmetica(datos);
    }

    @PostMapping("/geometrica")
    public SucesionResponse geometrica(
            @RequestBody GeometricaRequest datos) {

        return service.geometrica(datos);
    }
}