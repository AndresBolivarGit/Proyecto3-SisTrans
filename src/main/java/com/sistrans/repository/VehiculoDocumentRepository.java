package com.sistrans.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.sistrans.document.Vehiculo;

@Repository
public interface VehiculoDocumentRepository extends MongoRepository<Vehiculo, Integer> {

    Optional<Vehiculo> findByPlaca(String placa);

    List<Vehiculo> findByCedulaDueno(Integer cedulaDueno);
}
