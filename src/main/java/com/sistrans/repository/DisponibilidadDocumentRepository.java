package com.sistrans.repository;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.sistrans.document.Disponibilidad;

@Repository
public interface DisponibilidadDocumentRepository extends MongoRepository<Disponibilidad, Integer> {

    Optional<Disponibilidad> findByCedulaConductor(Integer cedulaConductor);

    List<Disponibilidad> findByCedulaConductorAndDiaAndFranjaHoraria(
            Integer cedulaConductor,
            Date dia,
            String franjaHoraria
    );
    List<Disponibilidad> findByCedulaConductorAndDiaAndFranjaHorariaAndIdNot(
            Integer cedulaConductor, Date dia, String franjaHoraria, Integer id);
}

