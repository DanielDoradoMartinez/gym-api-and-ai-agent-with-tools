package com.demo.gym.controlador;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.demo.gym.modelo.Actividad;
import com.demo.gym.repositorio.MonitorRepository;
import com.demo.gym.servicio.ActividadService;

@Controller
public class ActividadController {

    private final ActividadService actividadService;
    private final MonitorRepository monitorRepository;

    public ActividadController(ActividadService actividadService,
                               MonitorRepository monitorRepository) {
        this.actividadService = actividadService;
        this.monitorRepository = monitorRepository;
    }

    @GetMapping("/actividades")
    public String listarActividades(Model model) {
        model.addAttribute("actividades", actividadService.listarTodas());
        return "actividades";
    }

    @GetMapping("/actividades/nueva")
    public String nuevaActividad(Model model) {
        model.addAttribute("actividad", new Actividad());
        model.addAttribute("monitores", monitorRepository.findAll());
        return "actividad-form";
    }

    @PostMapping("/actividades")
    public String guardarActividad(Actividad actividad) {
        actividadService.guardar(actividad);
        return "redirect:/actividades";
    }

    @GetMapping("/actividades/editar/{id}")
    public String editarActividad(@PathVariable Long id, Model model) {

        Actividad actividad = actividadService.buscarPorId(id);

        if (actividad != null) {
            model.addAttribute("actividad", actividad);
            model.addAttribute("monitores", monitorRepository.findAll());
            return "actividad-form";
        }

        return "redirect:/actividades";
    }

    @GetMapping("/actividades/eliminar/{id}")
    public String eliminarActividad(@PathVariable Long id) {
        actividadService.eliminar(id);
        return "redirect:/actividades";
    }
}