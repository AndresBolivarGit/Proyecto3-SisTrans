package com.sistrans.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sistrans.document.Servicio;
import com.sistrans.service.ServicioMongoService;

@RestController
@RequestMapping("/api/mongo/servicios")
public class ServicioMongoController {

    private final ServicioMongoService service;

    public ServicioMongoController(ServicioMongoService service) {
        this.service = service;
    }

    // RFC1: histórico de servicios de un usuario de servicios
    @GetMapping("/usuario/{cedulaUsuario}")
    public ResponseEntity<List<Servicio>> obtenerHistorialUsuario(
            @PathVariable Integer cedulaUsuario) {

        List<Servicio> servicios = service.obtenerHistorialPorUsuario(cedulaUsuario);
        return ResponseEntity.ok(servicios);
    }

    @GetMapping
    public List<Servicio> getTodos() {
        return service.listarTodos();
    }

    @GetMapping("/solicitante/{cedula}")
    public List<Servicio> getPorSolicitante(@PathVariable Integer cedula) {
        return service.porSolicitante(cedula);
    }

    @GetMapping("/conductor/{cedula}")
    public List<Servicio> getPorConductor(@PathVariable Integer cedula) {
        return service.porConductor(cedula);
    }

    @GetMapping("/tipo/{tipo}")
    public List<Servicio> getPorTipo(@PathVariable String tipo) {
        return service.porTipo(tipo);
    }
}