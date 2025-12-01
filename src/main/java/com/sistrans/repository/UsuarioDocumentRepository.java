package com.sistrans.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.sistrans.document.Usuario;

@Repository
public interface UsuarioDocumentRepository extends MongoRepository<Usuario, Integer> {

    Optional<Usuario> findByCedula(Integer cedula);

    boolean existsByCedula(Integer cedula);

    boolean existsById(Integer id);
}
