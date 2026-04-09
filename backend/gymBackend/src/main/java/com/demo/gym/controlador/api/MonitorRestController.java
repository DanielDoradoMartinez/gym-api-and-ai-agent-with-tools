package com.demo.gym.controlador.api;



import org.springframework.web.bind.annotation.*;

import com.demo.gym.dto.MonitorDTO;
import com.demo.gym.servicio.MonitorService;

import java.util.List;

@RestController
@RequestMapping("/api/monitores")
public class MonitorRestController {

    private final MonitorService monitorService;

    public MonitorRestController(MonitorService monitorService) {
        this.monitorService = monitorService;
    }

    @GetMapping
    public List<MonitorDTO> listarMonitores() {
        return monitorService.listarTodosDTO();
    }
}