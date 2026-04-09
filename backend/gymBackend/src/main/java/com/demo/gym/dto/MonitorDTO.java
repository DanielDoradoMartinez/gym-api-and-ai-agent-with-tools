package com.demo.gym.dto;

import java.time.LocalDate;
import java.util.List;

public class MonitorDTO {

    private Long id;
    private String nombre;
    private String dni;
    private String telefono;
    private String correo;
    private LocalDate fechaEntrada;
    private String nick;
    private Boolean activo;

    private List<ActividadDTO> actividades;

    public MonitorDTO() {
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDni() {
        return dni;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public LocalDate getFechaEntrada() {
        return fechaEntrada;
    }

    public String getNick() {
        return nick;
    }

    public Boolean getActivo() {
        return activo;
    }

    public List<ActividadDTO> getActividades() {
        return actividades;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public void setFechaEntrada(LocalDate fechaEntrada) {
        this.fechaEntrada = fechaEntrada;
    }

    public void setNick(String nick) {
        this.nick = nick;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    public void setActividades(List<ActividadDTO> actividades) {
        this.actividades = actividades;
    }

    
}
