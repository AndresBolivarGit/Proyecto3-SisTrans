package com.sistrans.dto;

public class Rfc2TopConductorDTO {

    private Integer cedulaConductor;
    private String nombreConductor;
    private String correoConductor;
    private String celularConductor;
    private Long numeroServicios;

    public Rfc2TopConductorDTO() {
    }

    public Rfc2TopConductorDTO(Integer cedulaConductor, String nombreConductor,
                               String correoConductor, String celularConductor,
                               Long numeroServicios) {
        this.cedulaConductor = cedulaConductor;
        this.nombreConductor = nombreConductor;
        this.correoConductor = correoConductor;
        this.celularConductor = celularConductor;
        this.numeroServicios = numeroServicios;
    }

    public Integer getCedulaConductor() {
        return cedulaConductor;
    }

    public void setCedulaConductor(Integer cedulaConductor) {
        this.cedulaConductor = cedulaConductor;
    }

    public String getNombreConductor() {
        return nombreConductor;
    }

    public void setNombreConductor(String nombreConductor) {
        this.nombreConductor = nombreConductor;
    }

    public String getCorreoConductor() {
        return correoConductor;
    }

    public void setCorreoConductor(String correoConductor) {
        this.correoConductor = correoConductor;
    }

    public String getCelularConductor() {
        return celularConductor;
    }

    public void setCelularConductor(String celularConductor) {
        this.celularConductor = celularConductor;
    }

    public Long getNumeroServicios() {
        return numeroServicios;
    }

    public void setNumeroServicios(Long numeroServicios) {
        this.numeroServicios = numeroServicios;
    }
}
