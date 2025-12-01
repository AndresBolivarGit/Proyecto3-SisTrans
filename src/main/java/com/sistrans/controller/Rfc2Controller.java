package com.sistrans.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sistrans.dto.Rfc2TopConductorDTO;
import com.sistrans.service.ServicioMongoService;

@RestController
@RequestMapping("/api/mongo")
public class Rfc2Controller {

    private final ServicioMongoService servicioMongoService;

    public Rfc2Controller(ServicioMongoService servicioMongoService) {
        this.servicioMongoService = servicioMongoService;
    }

    // RFC2: Top 20 conductores
    @GetMapping("/top-conductores")
    public ResponseEntity<List<Rfc2TopConductorDTO>> getTopConductores() {
        List<Rfc2TopConductorDTO> lista = servicioMongoService.obtenerTop20Conductores();
        return ResponseEntity.ok(lista);
    }
}
