package com.demo.gym.controlador;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.demo.gym.dto.ResultadoInscripcionDTO;
import com.demo.gym.excepcion.BusinessException;
import com.demo.gym.excepcion.ResourceNotFoundException;
import com.demo.gym.repositorio.ActividadRepository;
import com.demo.gym.repositorio.SocioRepository;
import com.demo.gym.servicio.InscripcionService;

@Controller
public class InscripcionController {

    private final InscripcionService inscripcionService;
    private final SocioRepository socioRepository;
    private final ActividadRepository actividadRepository;

    public InscripcionController(InscripcionService inscripcionService,
                                 SocioRepository socioRepository,
                                 ActividadRepository actividadRepository) {
        this.inscripcionService = inscripcionService;
        this.socioRepository = socioRepository;
        this.actividadRepository = actividadRepository;
    }

    @GetMapping("/inscripciones")
    public String listarInscripciones(Model model) {
        model.addAttribute("inscripciones", inscripcionService.listarTodas());
        return "inscripciones";
    }

    @GetMapping("/inscripciones/nueva")
    public String nuevaInscripcion(Model model) {
        model.addAttribute("socios", socioRepository.findAll());
        model.addAttribute("actividades", actividadRepository.findAll());
        return "inscripcion-form";
    }

    @PostMapping("/inscripciones")
    public String guardarInscripcion(@RequestParam Long socio,
                                     @RequestParam Long actividad,
                                     Model model) {

        try {
            ResultadoInscripcionDTO resultado = inscripcionService.inscribirSocioEnActividad(socio, actividad);
            return "redirect:/inscripciones?mensaje=" + resultado.getMensaje();

        } catch (BusinessException | ResourceNotFoundException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("socios", socioRepository.findAll());
            model.addAttribute("actividades", actividadRepository.findAll());
            return "inscripcion-form";
        }
    }

    @GetMapping("/inscripciones/eliminar/{id}")
    public String eliminarInscripcion(@PathVariable Long id) {
        inscripcionService.cancelarInscripcion(id);
        return "redirect:/inscripciones";
    }
}