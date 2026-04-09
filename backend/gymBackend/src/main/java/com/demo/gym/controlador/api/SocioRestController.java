package com.demo.gym.controlador.api;



import org.springframework.web.bind.annotation.*;

import com.demo.gym.dto.SocioDTO;
import com.demo.gym.dto.TelefonoDTO;
import com.demo.gym.servicio.SocioService;

import java.util.List;

@RestController
@RequestMapping("/api")
public class SocioRestController {

    private final SocioService socioService;

    public SocioRestController(SocioService socioService) {
        this.socioService = socioService;
    }

    @GetMapping("/socios")
    public List<SocioDTO> listarSocios() {
        return socioService.listarTodosDTO();
    }

    @GetMapping("/socio/{id}")
    public SocioDTO obtenerSocio(@PathVariable Long id) {
        return socioService.buscarDTOPorId(id);
    }
    @GetMapping("/socios/{nombre}")
    public List<SocioDTO> obtenerSociosNombre(@PathVariable String nombre) {
        return socioService.buscarPorNombreDTO(nombre);
    }
    
     @GetMapping("/telefono/{id}")
    public TelefonoDTO obtenerTelefono(@PathVariable Long id) {
        return socioService.buscarTelefonoDTOPorId(id);
    }
}
