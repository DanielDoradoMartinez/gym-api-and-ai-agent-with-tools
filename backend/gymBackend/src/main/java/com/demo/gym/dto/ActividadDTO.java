package com.demo.gym.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({
    "id",
    "nombre",
    "descripcion",
    "precioBaseMes",
    "plazasMaximas",
    "activa",
    "monitorNombre"
})
public class ActividadDTO {

    private Long id;
    private String nombre;
    private String descripcion;
    private Double precioBaseMes;
    private Integer plazasMaximas;
    private Boolean activa;
    private String monitorNombre;

    public ActividadDTO() {
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public Double getPrecioBaseMes() {
        return precioBaseMes;
    }

    public Integer getPlazasMaximas() {
        return plazasMaximas;
    }

    public Boolean getActiva() {
        return activa;
    }

    public String getMonitorNombre() {
        return monitorNombre;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setPrecioBaseMes(Double precioBaseMes) {
        this.precioBaseMes = precioBaseMes;
    }

    public void setPlazasMaximas(Integer plazasMaximas) {
        this.plazasMaximas = plazasMaximas;
    }

    public void setActiva(Boolean activa) {
        this.activa = activa;
    }

    public void setMonitorNombre(String monitorNombre) {
        this.monitorNombre = monitorNombre;
    }
}