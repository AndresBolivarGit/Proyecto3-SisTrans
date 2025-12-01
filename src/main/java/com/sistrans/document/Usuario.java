package com.sistrans.document;

import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "usuarios")
public class Usuario {

    @Id
    private Integer id;

    private Integer cedula;
    private String nombre;
    private String correo;
    private String celular;
    private String rol; // "SERVICIOS" o "CONDUCTOR"

    private List<TarjetaEmbebida> tarjetas;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Integer getCedula() { return cedula; }
    public void setCedula(Integer cedula) { this.cedula = cedula; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getCelular() { return celular; }
    public void setCelular(String celular) { this.celular = celular; }

    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }

    public List<TarjetaEmbebida> getTarjetas() { return tarjetas; }
    public void setTarjetas(List<TarjetaEmbebida> tarjetas) { this.tarjetas = tarjetas; }
}
