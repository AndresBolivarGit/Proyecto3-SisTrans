package com.sistrans.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sistrans.document.Disponibilidad;
import com.sistrans.service.DisponibilidadMongoService;

@RestController
@RequestMapping("/api/mongo/disponibilidades")
public class DisponibilidadMongoController {

    private final DisponibilidadMongoService disponibilidadService;

    public DisponibilidadMongoController(DisponibilidadMongoService disponibilidadService) {
        this.disponibilidadService = disponibilidadService;
    }

    // RF4 – Registrar la disponibilidad de un conductor y su vehículo
    @PostMapping
    public ResponseEntity<Disponibilidad> crearDisponibilidad(
            @RequestBody Disponibilidad disponibilidad) {

        Disponibilidad creada = disponibilidadService.registrarDisponibilidad(disponibilidad);

        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }

    // RF5 – modificar disponibilidad
    @PutMapping("/{id}")
    public ResponseEntity<Disponibilidad> actualizarDisponibilidad(
            @PathVariable Integer id,
            @RequestBody Disponibilidad disponibilidad) {

        Disponibilidad actualizada =
                disponibilidadService.modificarDisponibilidad(id, disponibilidad);
        return ResponseEntity.ok(actualizada);
    }

}
