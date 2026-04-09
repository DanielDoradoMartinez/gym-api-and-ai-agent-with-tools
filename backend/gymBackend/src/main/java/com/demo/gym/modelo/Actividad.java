package com.demo.gym.modelo;

import jakarta.persistence.*;

@Entity
@Table(name = "actividades")
public class Actividad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String descripcion;
    private Double precioBaseMes;

    @ManyToOne
    @JoinColumn(name = "monitor_id")
    private Monitor monitor;
    private Integer plazasMaximas;
  
    private Boolean activa = true;
   

    public Actividad() {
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

    public Monitor getMonitor() {
        return monitor;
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

    public void setMonitor(Monitor monitor) {
        this.monitor = monitor;
    }
    public Integer getPlazasMaximas() {
        return plazasMaximas;
    }

    public void setPlazasMaximas(Integer plazasMaximas) {
        this.plazasMaximas = plazasMaximas;
    }
    public Boolean getActiva() {
        return activa;
    }

    public void setActiva(Boolean activa) {
        this.activa = activa;
    }

}