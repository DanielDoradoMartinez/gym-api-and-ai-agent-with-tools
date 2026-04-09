package com.demo.gym.controlador;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.demo.gym.modelo.Socio;
import com.demo.gym.repositorio.CategoriaRepository;
import com.demo.gym.servicio.SocioService;

@Controller
public class SocioController {

    private final SocioService socioService;
    private final CategoriaRepository categoriaRepository;
    public SocioController(SocioService socioService, CategoriaRepository categoriaRepository) {
        this.socioService = socioService;
        this.categoriaRepository = categoriaRepository;
    }
    @GetMapping("/socios")
    public String listarSocios(Model model) {
        model.addAttribute("socios", socioService.listarTodos());
        return "socios";
    }

    @GetMapping("/socios/nuevo")
    public String nuevoSocio(Model model) {
        model.addAttribute("socio", new Socio());
        model.addAttribute("categorias", categoriaRepository.findAll());
        return "socio-form";
    }

    @PostMapping("/socios")
    public String guardarSocio(@ModelAttribute Socio socio,
                            @RequestParam(required = false) Long categoriaId) {

        if (categoriaId != null) {
            socio.setCategoria(categoriaRepository.findById(categoriaId).orElse(null));
        } else {
            socio.setCategoria(null);
        }

        socioService.guardar(socio);
        return "redirect:/socios";
    }

    @GetMapping("/socios/editar/{id}")
    public String editarSocio(@PathVariable Long id, Model model) {
        model.addAttribute("categorias", categoriaRepository.findAll());
        Socio socio = socioService.buscarPorId(id);

        if (socio != null) {
            model.addAttribute("socio", socio);
            return "socio-form";
        }

        return "redirect:/socios";
    }

    @GetMapping("/socios/eliminar/{id}")
    public String eliminarSocio(@PathVariable Long id) {
        socioService.eliminar(id);
        return "redirect:/socios";
    }
}