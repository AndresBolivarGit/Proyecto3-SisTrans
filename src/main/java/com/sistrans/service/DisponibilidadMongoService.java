package com.sistrans.service;

import org.springframework.stereotype.Service;

import com.sistrans.document.Disponibilidad;
import com.sistrans.document.Usuario;
import com.sistrans.document.Vehiculo;
import com.sistrans.exception.BadRequestException;
import com.sistrans.exception.ConflictException;
import com.sistrans.repository.DisponibilidadDocumentRepository;
import com.sistrans.repository.UsuarioDocumentRepository;
import com.sistrans.repository.VehiculoDocumentRepository;

@Service
public class DisponibilidadMongoService {

    private final DisponibilidadDocumentRepository disponibilidadRepository;
    private final UsuarioDocumentRepository usuarioRepository;
    private final VehiculoDocumentRepository vehiculoRepository;

    public DisponibilidadMongoService(
            DisponibilidadDocumentRepository disponibilidadRepository,
            UsuarioDocumentRepository usuarioRepository,
            VehiculoDocumentRepository vehiculoRepository
    ) {
        this.disponibilidadRepository = disponibilidadRepository;
        this.usuarioRepository = usuarioRepository;
        this.vehiculoRepository = vehiculoRepository;
    }

    //rf4
    public Disponibilidad registrarDisponibilidad(Disponibilidad disponibilidad) {

        if (disponibilidad.getId() == null ||
            disponibilidad.getCedulaConductor() == null ||
            disponibilidad.getPlacaVehiculo() == null ||
            disponibilidad.getDia() == null ||
            disponibilidad.getFranjaHoraria() == null) {
            throw new BadRequestException("Todos los campos son obligatorios");
        }

        Usuario conductor = usuarioRepository.findByCedula(disponibilidad.getCedulaConductor())
                .orElseThrow(() ->
                        new BadRequestException("No existe usuario con cédula " + disponibilidad.getCedulaConductor())
                );

        if (!"CONDUCTOR".equalsIgnoreCase(conductor.getRol())) {
            throw new BadRequestException("El usuario no es CONDUCTOR");
        }

        Vehiculo vehiculo = vehiculoRepository.findByPlaca(disponibilidad.getPlacaVehiculo())
                .orElseThrow(() ->
                        new BadRequestException("No existe vehículo con placa " + disponibilidad.getPlacaVehiculo())
                );

        if (!vehiculo.getCedulaDueno().equals(disponibilidad.getCedulaConductor())) {
            throw new BadRequestException("El vehículo no pertenece al conductor");
        }

        if (disponibilidadRepository.findById(disponibilidad.getId()).isPresent()) {
            throw new ConflictException("Ya existe disponibilidad con id " + disponibilidad.getId());
        }

        boolean haySolapadas =
                !disponibilidadRepository.findByCedulaConductorAndDiaAndFranjaHoraria(
                        disponibilidad.getCedulaConductor(),
                        disponibilidad.getDia(),
                        disponibilidad.getFranjaHoraria()
                ).isEmpty();

        if (haySolapadas) {
            throw new ConflictException("El conductor ya tiene disponibilidad registrada en esa franja");
        }

        return disponibilidadRepository.save(disponibilidad);
    }

    //rf5
    public Disponibilidad modificarDisponibilidad(Integer id, Disponibilidad nueva) {

        Disponibilidad actual = disponibilidadRepository.findById(id)
                .orElseThrow(() -> new BadRequestException(
                        "No existe una disponibilidad con id " + id));

        if (nueva.getCedulaConductor() == null || nueva.getPlacaVehiculo() == null) {
            throw new BadRequestException("cedulaConductor y placaVehiculo no pueden ser nulos");
        }
        if (!actual.getCedulaConductor().equals(nueva.getCedulaConductor())
                || !actual.getPlacaVehiculo().equals(nueva.getPlacaVehiculo())) {
            throw new BadRequestException(
                    "No se puede cambiar el conductor ni el vehículo de la disponibilidad");
        }

        if (nueva.getDia() == null ||
            nueva.getFranjaHoraria() == null ||
            nueva.getTipoTransporte() == null ||
            nueva.getEstado() == null) {
            throw new BadRequestException(
                    "dia, franjaHoraria, tipoTransporte y estado son obligatorios");
        }

        boolean haySolapadas = !disponibilidadRepository
                .findByCedulaConductorAndDiaAndFranjaHorariaAndIdNot(
                        actual.getCedulaConductor(),
                        nueva.getDia(),
                        nueva.getFranjaHoraria(),
                        actual.getId())
                .isEmpty();

        if (haySolapadas) {
            throw new ConflictException(
                    "La nueva disponibilidad se superpone con otra del mismo conductor");
        }

        actual.setDia(nueva.getDia());
        actual.setFranjaHoraria(nueva.getFranjaHoraria());
        actual.setTipoTransporte(nueva.getTipoTransporte());
        actual.setEstado(nueva.getEstado());

        return disponibilidadRepository.save(actual);
    }

}
