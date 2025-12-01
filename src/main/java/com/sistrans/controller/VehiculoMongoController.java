package com.sistrans.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sistrans.document.Vehiculo;
import com.sistrans.service.VehiculoMongoService;

@RestController
@RequestMapping("/api/mongo/vehiculos")
public class VehiculoMongoController {

    private final VehiculoMongoService vehiculoMongoService;

    public VehiculoMongoController(VehiculoMongoService vehiculoMongoService) {
        this.vehiculoMongoService = vehiculoMongoService;
    }

    // RF3 – registrar vehículo para un CONDUCTOR
    @PostMapping
    public ResponseEntity<Vehiculo> registrarVehiculo(@RequestBody Vehiculo vehiculo) {
        Vehiculo creado = vehiculoMongoService.registrarVehiculoParaConductor(vehiculo);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    // Listar todos
    @GetMapping
    public List<Vehiculo> listarVehiculos() {
        return vehiculoMongoService.obtenerTodos();
    }

    // Listar por cédula de conductor
    @GetMapping("/conductor/{cedula}")
    public List<Vehiculo> listarPorConductor(@PathVariable Integer cedula) {
        return vehiculoMongoService.obtenerPorConductor(cedula);
    }
}
