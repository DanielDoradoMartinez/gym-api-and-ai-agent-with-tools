package com.demo.gym.servicio;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import com.demo.gym.dto.ResultadoInscripcionDTO;
import com.demo.gym.excepcion.BusinessException;
import com.demo.gym.excepcion.ResourceNotFoundException;
import com.demo.gym.modelo.Actividad;
import com.demo.gym.modelo.EstadoInscripcion;
import com.demo.gym.modelo.Inscripcion;
import com.demo.gym.modelo.Socio;
import com.demo.gym.repositorio.ActividadRepository;
import com.demo.gym.repositorio.InscripcionRepository;
import com.demo.gym.repositorio.SocioRepository;

import java.time.LocalDate;
import java.util.List;

@Service
public class InscripcionService {

    private final InscripcionRepository inscripcionRepository;
    private final SocioRepository socioRepository;
    private final ActividadRepository actividadRepository;

    public InscripcionService(InscripcionRepository inscripcionRepository,
                              SocioRepository socioRepository,
                              ActividadRepository actividadRepository) {
        this.inscripcionRepository = inscripcionRepository;
        this.socioRepository = socioRepository;
        this.actividadRepository = actividadRepository;
    }

    public List<Inscripcion> listarTodas() {
        return inscripcionRepository.findAll();
    }

    public void eliminar(Long id) {
        inscripcionRepository.deleteById(id);
    }

    public boolean existeInscripcion(Long socioId, Long actividadId) {
        return inscripcionRepository.existsBySocioIdAndActividadIdAndEstadoIn(
                socioId,
                actividadId,
                List.of(EstadoInscripcion.ACTIVA, EstadoInscripcion.ESPERA)
        );
    }

    @Transactional
    public ResultadoInscripcionDTO inscribirSocioEnActividad(Long socioId, Long actividadId) {

        Socio socio = socioRepository.findById(socioId)
                .orElseThrow(() -> new ResourceNotFoundException("No existe el socio con id " + socioId));

        Actividad actividad = actividadRepository.findById(actividadId)
                .orElseThrow(() -> new ResourceNotFoundException("No existe la actividad con id " + actividadId));

        if (socio.getActivo() == null || !socio.getActivo()) {
            throw new BusinessException("El socio no está activo.");
        }

        if (actividad.getActiva() == null || !actividad.getActiva()) {
            throw new BusinessException("La actividad no está activa.");
        }

        boolean yaExiste = inscripcionRepository.existsBySocioIdAndActividadIdAndEstadoIn(
                socioId,
                actividadId,
                List.of(EstadoInscripcion.ACTIVA, EstadoInscripcion.ESPERA)
        );

        if (yaExiste) {
            throw new BusinessException("El socio ya está inscrito o en lista de espera para esta actividad.");
        }

        long activas = inscripcionRepository.countByActividadIdAndEstado(
                actividadId,
                EstadoInscripcion.ACTIVA
        );

        Integer plazasMaximas = actividad.getPlazasMaximas();

        Inscripcion nueva = new Inscripcion();
        nueva.setSocio(socio);
        nueva.setActividad(actividad);
        nueva.setFechaInscripcion(LocalDate.now());

        if (plazasMaximas == null || activas < plazasMaximas) {
            nueva.setEstado(EstadoInscripcion.ACTIVA);
            inscripcionRepository.save(nueva);

            return new ResultadoInscripcionDTO(
                    "Inscripción realizada correctamente.",
                    EstadoInscripcion.ACTIVA.name(), null);
        } else {
            nueva.setEstado(EstadoInscripcion.ESPERA);
            inscripcionRepository.save(nueva);

            List<Inscripcion> espera = inscripcionRepository.findByActividadIdAndEstadoOrderByFechaInscripcionAsc(
                    actividadId,
                    EstadoInscripcion.ESPERA
            );

            int posicion = espera.size();

            return new ResultadoInscripcionDTO(
                    "No hay plazas disponibles. El socio ha sido añadido a la lista de espera.",
                    EstadoInscripcion.ESPERA.name(), posicion);
        }
    }

    @Transactional
    public ResultadoInscripcionDTO cancelarInscripcion(Long inscripcionId) {

        Inscripcion inscripcion = inscripcionRepository.findById(inscripcionId).orElseThrow(() -> new ResourceNotFoundException("No existe la inscripción con id " + inscripcionId));

        EstadoInscripcion estadoAnterior = inscripcion.getEstado();
        Long actividadId = inscripcion.getActividad().getId();

        inscripcion.setEstado(EstadoInscripcion.CANCELADA);
        inscripcionRepository.save(inscripcion);

        if (estadoAnterior == EstadoInscripcion.ACTIVA) {
            List<Inscripcion> enEspera = inscripcionRepository.findByActividadIdAndEstadoOrderByFechaInscripcionAsc(actividadId, EstadoInscripcion.ESPERA);

            if (!enEspera.isEmpty()) {
                Inscripcion promocionada = enEspera.get(0);
                promocionada.setEstado(EstadoInscripcion.ACTIVA);
                inscripcionRepository.save(promocionada);

                return new ResultadoInscripcionDTO(
                        "Inscripción cancelada. Se ha promocionado automáticamente a " +
                                promocionada.getSocio().getNombre() + " desde la lista de espera.",
                        EstadoInscripcion.CANCELADA.name(),
                        null
                );
            }
        }

        return new ResultadoInscripcionDTO(
                "Inscripción cancelada correctamente.",
                EstadoInscripcion.CANCELADA.name(),
                null
        );
    }
}