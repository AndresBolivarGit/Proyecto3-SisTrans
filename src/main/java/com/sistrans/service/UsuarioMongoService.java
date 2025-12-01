package com.sistrans.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.sistrans.document.Usuario;
import com.sistrans.exception.UsuarioDuplicadoException;
import com.sistrans.repository.UsuarioDocumentRepository;

@Service
public class UsuarioMongoService {

    private final UsuarioDocumentRepository usuarioRepository;

    public UsuarioMongoService(UsuarioDocumentRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

        // GET todos
    public List<Usuario> obtenerTodos() {
        return usuarioRepository.findAll();
    }

    // GET por cédula
    public Optional<Usuario> obtenerPorCedula(Integer cedula) {
        return usuarioRepository.findByCedula(cedula);
    }

    public Usuario registrarUsuarioServicios(Usuario usuario) {

        if (usuarioRepository.existsById(usuario.getId())) {
            throw new UsuarioDuplicadoException(
                    "Ya existe un usuario con id " + usuario.getId());
        }

        if (usuarioRepository.existsByCedula(usuario.getCedula())) {
            throw new UsuarioDuplicadoException(
                    "Ya existe un usuario con cédula " + usuario.getCedula());
        }
        usuario.setRol("SERVICIOS");
        return usuarioRepository.save(usuario);
    }

    public Usuario registrarUsuarioConductor(Usuario usuario) {

        if (usuarioRepository.existsById(usuario.getId())) {
            throw new UsuarioDuplicadoException(
                    "Ya existe un usuario con id " + usuario.getId());
        }

        if (usuarioRepository.existsByCedula(usuario.getCedula())) {
            throw new UsuarioDuplicadoException(
                    "Ya existe un usuario con cédula " + usuario.getCedula());
        }
        usuario.setRol("CONDUCTOR");
        return usuarioRepository.save(usuario);
    }
}
