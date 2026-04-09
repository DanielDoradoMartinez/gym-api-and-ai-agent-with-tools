package com.demo.gym.dto;


import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.time.LocalDate;
import java.util.List;

@JsonPropertyOrder({
    "id",
    "nombre",
    "apellidos",
    "dni",
    "fechaNacimiento",
    "correo",   
    "categoria",
    "cuotaMensual",     
    "actividades"
})
public class SocioDTO {

    private Long id;
    private String nombre;
    private String apellidos;
   
    private String dni;
    private LocalDate fechaNacimiento;
   
    private String correo;
    private LocalDate fechaEntrada;
    private String categoria;
    private Double cuotaMensual;
 
    private Boolean activo;
   private List<Long> actividades;

    public SocioDTO() {
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }
    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getDni() {
        return dni;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

  

    public String getCorreo() {
        return correo;
    }

    public LocalDate getFechaEntrada() {
        return fechaEntrada;
    }

    public String getCategoria() {
        return categoria;
    }

    public Boolean getActivo() {
        return activo;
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

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

   

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public void setFechaEntrada(LocalDate fechaEntrada) {
        this.fechaEntrada = fechaEntrada;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

   
    public Double getCuotaMensual() {
        return cuotaMensual;
    }

    public void setCuotaMensual(Double cuotaMensual) {
        this.cuotaMensual = cuotaMensual;
    }
    public List<Long> getActividades() {
    return actividades;
}

public void setActividades(List<Long> actividades) {
    this.actividades = actividades;
}

}
