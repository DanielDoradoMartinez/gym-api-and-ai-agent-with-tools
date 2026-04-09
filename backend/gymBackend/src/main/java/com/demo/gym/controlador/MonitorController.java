package com.demo.gym.controlador;


import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.demo.gym.excepcion.BusinessException;
import com.demo.gym.modelo.Monitor;
import com.demo.gym.servicio.MonitorService;

@Controller
public class MonitorController {

    private final MonitorService monitorService;

    public MonitorController(MonitorService monitorService) {
        this.monitorService = monitorService;
    }

    @GetMapping("/monitores")
    public String listarMonitores(Model model) {
        model.addAttribute("monitores", monitorService.listarTodos());
        return "monitores";
    }

    @GetMapping("/monitores/nuevo")
    public String nuevoMonitor(Model model) {
        model.addAttribute("monitor", new Monitor());
        return "monitor-form";
    }

    @PostMapping("/monitores")
    public String guardarMonitor(@Valid @ModelAttribute("monitor") Monitor monitor, BindingResult bindingResult, Model model) {

        if (bindingResult.hasErrors()) {
            return "monitor-form";
        }

        try {
            monitorService.guardar(monitor);
        } catch (BusinessException e) {
            model.addAttribute("errorGeneral", e.getMessage());
            return "monitor-form";
        }

        return "redirect:/monitores";
    }

    @GetMapping("/monitores/editar/{id}")
    public String editarMonitor(@PathVariable Long id, Model model) {
        Monitor monitor = monitorService.buscarPorId(id);

        if (monitor != null) {
            model.addAttribute("monitor", monitor);
            return "monitor-form";
        }

        return "redirect:/monitores";
    }

    @GetMapping("/monitores/eliminar/{id}")
    public String eliminarMonitor(@PathVariable Long id) {
        monitorService.eliminar(id);
        return "redirect:/monitores";
    }
}