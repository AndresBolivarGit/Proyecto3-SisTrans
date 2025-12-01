package com.sistrans.document;

import java.util.Date;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Document(collection = "disponibilidades")
public class Disponibilidad {

    @Id
    private Integer id;

    @Field("cedulaConductor")
    private Integer cedulaConductor;

    @Field("placaVehiculo")
    private String placaVehiculo;

    @Field("dia")
    private Date dia;

    @Field("franjaHoraria")
    private String franjaHoraria;

    @Field("tipoTransporte")
    private String tipoTransporte; // TRANSPORTE_PASAJEROS / TRANSPORTE_MERCANCIA / ENTREGA_COMIDA

    @Field("estado")
    private String estado;         // DISPONIBLE / ENSERVICIO

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Integer getCedulaConductor() { return cedulaConductor; }
    public void setCedulaConductor(Integer cedulaConductor) { this.cedulaConductor = cedulaConductor; }

    public String getPlacaVehiculo() { return placaVehiculo; }
    public void setPlacaVehiculo(String placaVehiculo) { this.placaVehiculo = placaVehiculo; }

    public Date getDia() { return dia; }
    public void setDia(Date dia) { this.dia = dia; }

    public String getFranjaHoraria() { return franjaHoraria; }
    public void setFranjaHoraria(String franjaHoraria) { this.franjaHoraria = franjaHoraria; }

    public String getTipoTransporte() { return tipoTransporte; }
    public void setTipoTransporte(String tipoTransporte) { this.tipoTransporte = tipoTransporte; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
