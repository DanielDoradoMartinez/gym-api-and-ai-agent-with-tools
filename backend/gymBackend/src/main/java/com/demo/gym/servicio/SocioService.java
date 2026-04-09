package com.demo.gym.servicio;


import org.springframework.stereotype.Service;

import com.demo.gym.dto.SocioDTO;
import com.demo.gym.dto.TelefonoDTO;
import com.demo.gym.modelo.Socio;
import com.demo.gym.repositorio.SocioRepository;

import java.util.List;

@Service
public class SocioService {

    private final SocioRepository socioRepository;

    public SocioService(SocioRepository socioRepository) {
        this.socioRepository = socioRepository;
    }

    public List<Socio> listarTodos() {
        return socioRepository.findAll();
    }
    public List<SocioDTO> buscarPorNombreDTO(String nombre) {
        return socioRepository.findByNombre(nombre)
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public Socio buscarPorId(Long id) {
        return socioRepository.findById(id).orElse(null);
    }

    public Socio guardar(Socio socio) {
        return socioRepository.save(socio);
    }

    public void eliminar(Long id) {
        socioRepository.deleteById(id);
    }

    public List<SocioDTO> listarTodosDTO() {
        return socioRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public SocioDTO buscarDTOPorId(Long id) {
        Socio socio = socioRepository.findById(id).orElse(null);
        return socio != null ? toDTO(socio) : null;
    }

    public SocioDTO toDTO(Socio socio) {
        SocioDTO dto = new SocioDTO();

        dto.setId(socio.getId());
        dto.setNombre(socio.getNombre());
        dto.setApellidos(socio.getApellidos());
        dto.setDni(socio.getDni());
        dto.setFechaNacimiento(socio.getFechaNacimiento());      
        dto.setCorreo(socio.getCorreo());
        dto.setFechaEntrada(socio.getFechaEntrada());
        dto.setCategoria(socio.getCategoria().getNombre());
        dto.setCuotaMensual(socio.getCategoria().getCuotaMensual());
        dto.setActivo(socio.getActivo());

        List<Long> actividades = socio.getInscripciones() == null? List.of(): socio.getInscripciones()
            .stream()
            .map(inscripcion -> inscripcion.getActividad().getId())
            .toList();

        dto.setActividades(actividades);

        return dto;
    }
    public TelefonoDTO toTelefonoDTO(Socio socio) {
        TelefonoDTO dto = new TelefonoDTO();
        dto.setId(socio.getId());
        dto.setNumero(socio.getTelefono());
        return dto;
    }
    public TelefonoDTO buscarTelefonoDTOPorId(Long id) {
        Socio socio = socioRepository.findById(id).orElse(null);
        return socio != null ? toTelefonoDTO(socio) : null;
    }
}