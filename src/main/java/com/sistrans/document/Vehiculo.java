package com.sistrans.document;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "vehiculos")
public class Vehiculo {

    @Id
    private Integer id;

    private String placa;             // única
    private String tipo;              // "carro", "camioneta", "motocicleta", "PICKUP"
    private String marca;
    private Integer modelo;
    private String color;
    private String ciudadPlaca;
    private Integer capacidadPasajero;
    private String nivelTransporte;   // "ESTANDAR", "CONFORT", "LARGE" o null
    private Integer cedulaDueno;      // cédula del CONDUCTOR

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public Integer getModelo() { return modelo; }
    public void setModelo(Integer modelo) { this.modelo = modelo; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public String getCiudadPlaca() { return ciudadPlaca; }
    public void setCiudadPlaca(String ciudadPlaca) { this.ciudadPlaca = ciudadPlaca; }

    public Integer getCapacidadPasajero() { return capacidadPasajero; }
    public void setCapacidadPasajero(Integer capacidadPasajero) { this.capacidadPasajero = capacidadPasajero; }

    public String getNivelTransporte() { return nivelTransporte; }
    public void setNivelTransporte(String nivelTransporte) { this.nivelTransporte = nivelTransporte; }

    public Integer getCedulaDueno() { return cedulaDueno; }
    public void setCedulaDueno(Integer cedulaDueno) { this.cedulaDueno = cedulaDueno; }
}
