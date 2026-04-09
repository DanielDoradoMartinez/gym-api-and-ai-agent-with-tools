package com.demo.gym.servicio;

import org.springframework.stereotype.Service;

import com.demo.gym.dto.ActividadDTO;
import com.demo.gym.dto.MonitorDTO;
import com.demo.gym.excepcion.BusinessException;
import com.demo.gym.modelo.Monitor;
import com.demo.gym.repositorio.MonitorRepository;

import java.util.List;

@Service
public class MonitorService {

    private final MonitorRepository monitorRepository;

    public MonitorService(MonitorRepository monitorRepository) {
        this.monitorRepository = monitorRepository;
    }

    public List<Monitor> listarTodos() {
        return monitorRepository.findAll();
    }

    public Monitor buscarPorId(Long id) {
        return monitorRepository.findById(id).orElse(null);
    }

    public Monitor guardar(Monitor monitor) {

        Monitor existentePorDni = monitorRepository.findByDni(monitor.getDni()).orElse(null);
        if (existentePorDni != null && !existentePorDni.getId().equals(monitor.getId())) {
            throw new BusinessException("Ya existe un monitor con ese DNI.");
        }

        Monitor existentePorNick = monitorRepository.findByNick(monitor.getNick()).orElse(null);
        if (existentePorNick != null && !existentePorNick.getId().equals(monitor.getId())) {
            throw new BusinessException("Ya existe un monitor con ese nick.");
        }

        if (monitor.getActivo() == null) {
            monitor.setActivo(true);
        }

        return monitorRepository.save(monitor);
    }

    public void eliminar(Long id) {
        monitorRepository.deleteById(id);
    }

    public List<MonitorDTO> listarTodosDTO() {
        return monitorRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public MonitorDTO buscarDTOPorId(Long id) {
        Monitor monitor = monitorRepository.findById(id).orElse(null);
        return monitor != null ? toDTO(monitor) : null;
    }

    public MonitorDTO toDTO(Monitor monitor) {
        MonitorDTO dto = new MonitorDTO();

        dto.setId(monitor.getId());
        dto.setNombre(monitor.getNombre());
        dto.setDni(monitor.getDni());
        dto.setTelefono(monitor.getTelefono());
        dto.setCorreo(monitor.getCorreo());
        dto.setFechaEntrada(monitor.getFechaEntrada());
        dto.setNick(monitor.getNick());
        dto.setActivo(monitor.getActivo());

        List<ActividadDTO> actividades = monitor.getActividades() == null
                ? List.of()
                : monitor.getActividades().stream()
                    .map(a -> {
                        ActividadDTO adto = new ActividadDTO();
                        adto.setId(a.getId());
                        adto.setNombre(a.getNombre());
                        return adto;
                    })
                    .toList();

        dto.setActividades(actividades);

        return dto;
    }
}