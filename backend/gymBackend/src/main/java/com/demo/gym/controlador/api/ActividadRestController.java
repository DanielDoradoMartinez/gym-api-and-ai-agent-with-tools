package com.demo.gym.controlador.api;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.gym.dto.ActividadDTO;
import com.demo.gym.servicio.ActividadService;


@RestController
@RequestMapping("/api")
public class ActividadRestController {

    

    private final ActividadService actividadService;

    public ActividadRestController(ActividadService actividadService) {
        this.actividadService = actividadService;
    }

  
  

    @GetMapping("/actividades")
    public List<ActividadDTO> listarActividades() {
        return actividadService.listarDTO();
    }


}
