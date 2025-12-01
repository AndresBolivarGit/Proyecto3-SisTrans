package com.sistrans.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sistrans.document.Usuario;
import com.sistrans.document.Vehiculo;
import com.sistrans.exception.BadRequestException;
import com.sistrans.exception.ConflictException;
import com.sistrans.repository.UsuarioDocumentRepository;
import com.sistrans.repository.VehiculoDocumentRepository;

@Service
public class VehiculoMongoService {

    private final VehiculoDocumentRepository vehiculoRepository;
    private final UsuarioDocumentRepository usuarioRepository;

    public VehiculoMongoService(VehiculoDocumentRepository vehiculoRepository,
                                UsuarioDocumentRepository usuarioRepository) {
        this.vehiculoRepository = vehiculoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    // RF3: Registrar vehículo para un CONDUCTOR
    public Vehiculo registrarVehiculoParaConductor(Vehiculo vehiculo) {


        if (vehiculo.getId() == null ||
            vehiculo.getPlaca() == null ||
            vehiculo.getCedulaDueno() == null) {
            throw new BadRequestException("id, placa y cedulaDueno son obligatorios");
        }

        // 1. Validar que el dueño exista y sea CONDUCTOR
        Usuario conductor = usuarioRepository.findByCedula(vehiculo.getCedulaDueno())
                .orElseThrow(() -> new BadRequestException(
                        "No existe un usuario con cédula " + vehiculo.getCedulaDueno()));

        if (!"CONDUCTOR".equalsIgnoreCase(conductor.getRol())) {
            throw new BadRequestException(
                    "El usuario con cédula " + vehiculo.getCedulaDueno() + " no tiene rol CONDUCTOR");
        }

        // 2. Validar que no se repita id ni placa
        if (vehiculoRepository.findById(vehiculo.getId()).isPresent()) {
            throw new ConflictException("Ya existe un vehículo con id " + vehiculo.getId());
        }

        // 3. Calcular nivelTransporte (solo si tiene capacidad)
        vehiculo.setNivelTransporte(
                calcularNivelTransporte(vehiculo.getCapacidadPasajero()));

        return vehiculoRepository.save(vehiculo);
    }

    private String calcularNivelTransporte(Integer capacidadPasajero) {
        if (capacidadPasajero == null) {
            return null;
        }
        if (capacidadPasajero <= 4) return "ESTANDAR";
        if (capacidadPasajero <= 6) return "CONFORT";
        return "LARGE";
    }

    public List<Vehiculo> obtenerTodos() {
        return vehiculoRepository.findAll();
    }

    public List<Vehiculo> obtenerPorConductor(Integer cedulaDueno) {
        return vehiculoRepository.findByCedulaDueno(cedulaDueno);
    }
}
