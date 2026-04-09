package com.demo.gym.modelo;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "monitores")
public class Monitor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @NotBlank(message = "El DNI es obligatorio")
    @Column(unique = true)
    private String dni;

    @Pattern(
        regexp = "^[0-9]{9}$",
        message = "El teléfono debe tener 9 dígitos"
    )
    private String telefono;

    @Email(message = "El correo debe tener un formato válido")
    private String correo;

    @PastOrPresent(message = "La fecha de entrada no puede ser futura")
    private LocalDate fechaEntrada;

    @NotBlank(message = "El nick es obligatorio")
    @Column(unique = true)
    private String nick;

    private Boolean activo = true;

    @OneToMany(mappedBy = "monitor")
    private List<Actividad> actividades;

    public Monitor() {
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

    public List<Actividad> getActividades() {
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

    public void setActividades(List<Actividad> actividades) {
        this.actividades = actividades;
    }
}