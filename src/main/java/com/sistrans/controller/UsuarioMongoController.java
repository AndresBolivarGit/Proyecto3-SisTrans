package com.sistrans.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sistrans.document.Usuario;
import com.sistrans.service.UsuarioMongoService;

@RestController
@RequestMapping("/api/mongo/usuarios")
public class UsuarioMongoController {

    private final UsuarioMongoService service;

    public UsuarioMongoController(UsuarioMongoService service) {
        this.service = service;
    }

    // GET todos
    @GetMapping
    public List<Usuario> getTodos() {
        return service.obtenerTodos();
    }

    // GET por cédula
    @GetMapping("/{cedula}")
    public ResponseEntity<Usuario> getPorCedula(@PathVariable Integer cedula) {
        return service.obtenerPorCedula(cedula)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // RF1: Registrar usuario de SERVICIOS
    @PostMapping("/servicios")
    public ResponseEntity<Usuario> crearUsuarioServicios(@RequestBody Usuario usuario) {
        Usuario creado = service.registrarUsuarioServicios(usuario);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    // RF2: Registrar usuario CONDUCTOR
    @PostMapping("/conductores")
    public ResponseEntity<Usuario> crearUsuarioConductor(@RequestBody Usuario usuario) {
        Usuario creado = service.registrarUsuarioConductor(usuario);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }
}
