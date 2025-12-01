package com.sistrans.document;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "servicios")
public class Servicio {

    @Id
    private Integer id; // _id

    private LocalDateTime fechaHoraInicio;
    private LocalDateTime fechaHoraFin;
    private String distancia;
    private Double costoTotal;

    private String tipo; // "PASAJEROS", "COMIDA", "MERCANCIA"

    private Integer cedulaSolicitante;
    private Integer cedulaConductor;
    private String placaVehiculo;
    private String tarjetaCredito;

    private OrigenEmbebido origen;
    private List<DestinoEmbebido> destinos;
    private DetalleEmbebido detalle;

    // ---------- clases embebidas ----------

    public static class OrigenEmbebido {
        private Integer idOrigen;
        private String direccion;
        private String ciudad;
        private String coordenadas;
        private String tipoPunto; // "ORIGEN"

        public Integer getIdOrigen() { return idOrigen; }
        public void setIdOrigen(Integer idOrigen) { this.idOrigen = idOrigen; }
        public String getDireccion() { return direccion; }
        public void setDireccion(String direccion) { this.direccion = direccion; }
        public String getCiudad() { return ciudad; }
        public void setCiudad(String ciudad) { this.ciudad = ciudad; }
        public String getCoordenadas() { return coordenadas; }
        public void setCoordenadas(String coordenadas) { this.coordenadas = coordenadas; }
        public String getTipoPunto() { return tipoPunto; }
        public void setTipoPunto(String tipoPunto) { this.tipoPunto = tipoPunto; }
    }

    public static class DestinoEmbebido {
        private Integer idDestino;
        private String direccion;
        private String ciudad;
        private String coordenadas;
        private String tipoPunto; // "DESTINO"
        private Integer orden;

        public Integer getIdDestino() { return idDestino; }
        public void setIdDestino(Integer idDestino) { this.idDestino = idDestino; }
        public String getDireccion() { return direccion; }
        public void setDireccion(String direccion) { this.direccion = direccion; }
        public String getCiudad() { return ciudad; }
        public void setCiudad(String ciudad) { this.ciudad = ciudad; }
        public String getCoordenadas() { return coordenadas; }
        public void setCoordenadas(String coordenadas) { this.coordenadas = coordenadas; }
        public String getTipoPunto() { return tipoPunto; }
        public void setTipoPunto(String tipoPunto) { this.tipoPunto = tipoPunto; }
        public Integer getOrden() { return orden; }
        public void setOrden(Integer orden) { this.orden = orden; }
    }

    public static class DetalleEmbebido {
        private Integer idDetalle;
        private String nivel;             // "ESTANDAR","CONFORT","LARGE" o null
        private String nombreRestaurante; // para COMIDA
        private Double carga;             // para MERCANCIA

        public Integer getIdDetalle() { return idDetalle; }
        public void setIdDetalle(Integer idDetalle) { this.idDetalle = idDetalle; }
        public String getNivel() { return nivel; }
        public void setNivel(String nivel) { this.nivel = nivel; }
        public String getNombreRestaurante() { return nombreRestaurante; }
        public void setNombreRestaurante(String nombreRestaurante) { this.nombreRestaurante = nombreRestaurante; }
        public Double getCarga() { return carga; }
        public void setCarga(Double carga) { this.carga = carga; }
    }


    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public LocalDateTime getFechaHoraInicio() { return fechaHoraInicio; }
    public void setFechaHoraInicio(LocalDateTime fechaHoraInicio) { this.fechaHoraInicio = fechaHoraInicio; }
    public LocalDateTime getFechaHoraFin() { return fechaHoraFin; }
    public void setFechaHoraFin(LocalDateTime fechaHoraFin) { this.fechaHoraFin = fechaHoraFin; }
    public String getDistancia() { return distancia; }
    public void setDistancia(String distancia) { this.distancia = distancia; }
    public Double getCostoTotal() { return costoTotal; }
    public void setCostoTotal(Double costoTotal) { this.costoTotal = costoTotal; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public Integer getCedulaSolicitante() { return cedulaSolicitante; }
    public void setCedulaSolicitante(Integer cedulaSolicitante) { this.cedulaSolicitante = cedulaSolicitante; }
    public Integer getCedulaConductor() { return cedulaConductor; }
    public void setCedulaConductor(Integer cedulaConductor) { this.cedulaConductor = cedulaConductor; }
    public String getPlacaVehiculo() { return placaVehiculo; }
    public void setPlacaVehiculo(String placaVehiculo) { this.placaVehiculo = placaVehiculo; }
    public String getTarjetaCredito() { return tarjetaCredito; }
    public void setTarjetaCredito(String tarjetaCredito) { this.tarjetaCredito = tarjetaCredito; }
    public OrigenEmbebido getOrigen() { return origen; }
    public void setOrigen(OrigenEmbebido origen) { this.origen = origen; }
    public List<DestinoEmbebido> getDestinos() { return destinos; }
    public void setDestinos(List<DestinoEmbebido> destinos) { this.destinos = destinos; }
    public DetalleEmbebido getDetalle() { return detalle; }
    public void setDetalle(DetalleEmbebido detalle) { this.detalle = detalle; }
}
