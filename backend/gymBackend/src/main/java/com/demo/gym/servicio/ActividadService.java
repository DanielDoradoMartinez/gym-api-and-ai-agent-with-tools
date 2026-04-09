package com.demo.gym.servicio;



import org.springframework.stereotype.Service;

import com.demo.gym.dto.ActividadDTO;
import com.demo.gym.modelo.Actividad;
import com.demo.gym.repositorio.ActividadRepository;

import java.util.List;

@Service
public class ActividadService {

    private final ActividadRepository actividadRepository;

    public ActividadService(ActividadRepository actividadRepository) {
        this.actividadRepository = actividadRepository;
    }

    public List<Actividad> listarTodas() {
        return actividadRepository.findAll();
    }
     public List<ActividadDTO> listarDTO() {
        return actividadRepository.findAll().stream()
                .map(this::toDTO)
                .toList();
    }


    public Actividad buscarPorId(Long id) {
        return actividadRepository.findById(id).orElse(null);
    }

    public Actividad guardar(Actividad actividad) {
        return actividadRepository.save(actividad);
    }

    public void eliminar(Long id) {
        actividadRepository.deleteById(id);
    }
    public ActividadDTO toDTO(Actividad actividad) {

        if (actividad == null) {
            return null;
        }

        ActividadDTO dto = new ActividadDTO();

        dto.setId(actividad.getId());
        dto.setNombre(actividad.getNombre());
        dto.setDescripcion(actividad.getDescripcion());
        dto.setPrecioBaseMes(actividad.getPrecioBaseMes());
        dto.setPlazasMaximas(actividad.getPlazasMaximas());
        dto.setActiva(actividad.getActiva());

        if (actividad.getMonitor() != null) {
            dto.setMonitorNombre(actividad.getMonitor().getNombre());
        }

        return dto;
    }

 
}