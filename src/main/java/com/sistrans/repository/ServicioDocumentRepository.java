package com.sistrans.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.Aggregation;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.sistrans.document.Servicio;



@Repository
public interface ServicioDocumentRepository extends MongoRepository<Servicio, Integer> {

    List<Servicio> findByCedulaSolicitante(Integer cedulaSolicitante);

    List<Servicio> findByCedulaConductor(Integer cedulaConductor);

    List<Servicio> findByTipo(String tipo);

    //rfc2
    @Aggregation(pipeline = {
        "{ $group: { _id: '$cedulaConductor', totalServicios: { $sum: 1 } } }",
        "{ $sort: { totalServicios: -1 } }",
        "{ $limit: 20 }"
    })
    List<TopConductorProjection> findTop20Conductores();
}