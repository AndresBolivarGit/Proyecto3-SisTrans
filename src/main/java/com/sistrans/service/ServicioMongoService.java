package com.sistrans.service;

import java.util.List;
import java.util.stream.Collectors;

import org.bson.Document;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.aggregation.Aggregation;
import org.springframework.data.mongodb.core.aggregation.AggregationResults;
import org.springframework.stereotype.Service;

import com.sistrans.document.Servicio;
import com.sistrans.dto.Rfc2TopConductorDTO;
import com.sistrans.document.Usuario;
import com.sistrans.exception.BadRequestException;
import com.sistrans.repository.ServicioDocumentRepository;
import com.sistrans.repository.UsuarioDocumentRepository;

@Service
public class ServicioMongoService {

    private final ServicioDocumentRepository repo;
    private final UsuarioDocumentRepository usuarioRepository;
    private final MongoTemplate mongoTemplate;

    public ServicioMongoService(MongoTemplate mongoTemplate,ServicioDocumentRepository repo,
                               UsuarioDocumentRepository usuarioRepository) {
        this.repo = repo;
        this.mongoTemplate = mongoTemplate;
        this.usuarioRepository = usuarioRepository;
    }

    //rfc1
    public List<Servicio> obtenerHistorialPorUsuario(Integer cedulaUsuario) {

        if (cedulaUsuario == null) {
            throw new BadRequestException("La cédula del usuario es obligatoria");
        }

        // Devuelve la lista (puede ser vacía si no tiene servicios)
        return repo.findByCedulaSolicitante(cedulaUsuario);
    }

    public List<Rfc2TopConductorDTO> obtenerTop20Conductores() {

        Aggregation agg = Aggregation.newAggregation(

                Aggregation.group("cedulaConductor")
                        .count().as("totalServicios"),

                Aggregation.sort(Sort.Direction.DESC, "totalServicios"),
                // Solo los 20 primeros
                Aggregation.limit(20)
        );


        AggregationResults<Document> resultados =
                mongoTemplate.aggregate(agg, "servicios", Document.class);


        return resultados.getMappedResults().stream()
                .map(doc -> {
                    Integer cedula = doc.getInteger("_id");

                    Number n = doc.get("totalServicios", Number.class);
                    long total = (n == null) ? 0L : n.longValue();

                    Usuario u = usuarioRepository.findByCedula(cedula).orElse(null);

                    String nombre  = (u != null) ? u.getNombre()  : null;
                    String correo  = (u != null) ? u.getCorreo()  : null;
                    String celular = (u != null) ? u.getCelular() : null;

                    Rfc2TopConductorDTO dto = new Rfc2TopConductorDTO();
                    dto.setCedulaConductor(cedula);
                    dto.setNombreConductor(nombre);
                    dto.setCorreoConductor(correo);;
                    dto.setCelularConductor(celular);;
                    dto.setNumeroServicios(total);
                    return dto;
                })
                .collect(Collectors.toList());
    }

    public List<Servicio> listarTodos() {
        return repo.findAll();
    }

    public List<Servicio> porSolicitante(Integer cedulaSolicitante) {
        return repo.findByCedulaSolicitante(cedulaSolicitante);
    }

    public List<Servicio> porConductor(Integer cedulaConductor) {
        return repo.findByCedulaConductor(cedulaConductor);
    }

    public List<Servicio> porTipo(String tipo) {
        return repo.findByTipo(tipo);
    }
}