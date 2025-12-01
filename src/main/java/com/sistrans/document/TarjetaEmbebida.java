package com.sistrans.document;

import java.util.Date;

import org.springframework.data.mongodb.core.mapping.Field;

public class TarjetaEmbebida {

    @Field("idTarjeta")
    private Integer idTarjeta;

    @Field("numero")
    private String numero;

    @Field("nombreTarjeta")
    private String nombreTarjeta;

    @Field("fechaVencimiento")
    private Date fechaVencimiento;

    @Field("codigoSeguridad")
    private String codigoSeguridad;

    public Integer getIdTarjeta() { return idTarjeta; }
    public void setIdTarjeta(Integer idTarjeta) { this.idTarjeta = idTarjeta; }

    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }

    public String getNombreTarjeta() { return nombreTarjeta; }
    public void setNombreTarjeta(String nombreTarjeta) { this.nombreTarjeta = nombreTarjeta; }

    public Date getFechaVencimiento() { return fechaVencimiento; }
    public void setFechaVencimiento(Date fechaVencimiento) { this.fechaVencimiento = fechaVencimiento; }

    public String getCodigoSeguridad() { return codigoSeguridad; }
    public void setCodigoSeguridad(String codigoSeguridad) { this.codigoSeguridad = codigoSeguridad; }
}
