package com.demo.gym.dto;



public class ResultadoInscripcionDTO {

    private String mensaje;
    private String estado;
    private Integer posicionEspera;

    public ResultadoInscripcionDTO() {
    }

    public ResultadoInscripcionDTO(String mensaje, String estado, Integer posicionEspera) {
        this.mensaje = mensaje;
        this.estado = estado;
        this.posicionEspera = posicionEspera;
    }

    public String getMensaje() {
        return mensaje;
    }

    public String getEstado() {
        return estado;
    }

    public Integer getPosicionEspera() {
        return posicionEspera;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public void setPosicionEspera(Integer posicionEspera) {
        this.posicionEspera = posicionEspera;
    }
}
