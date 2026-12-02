package co.sena.adso.asesor.controller;

import co.sena.adso.asesor.dto.AsesorRequest;
import co.sena.adso.asesor.dto.AsesorResponse;
import co.sena.adso.asesor.service.AsesorService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/simulador")
public class AsesorController {

    private final AsesorService service;

    public AsesorController(AsesorService service) {
        this.service = service;
    }

    @PostMapping("/asesor")
    public AsesorResponse simular(
            @RequestBody AsesorRequest datos) {

        return service.simular(datos);
    }
}