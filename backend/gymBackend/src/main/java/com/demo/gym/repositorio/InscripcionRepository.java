package com.demo.gym.repositorio;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.gym.modelo.EstadoInscripcion;
import com.demo.gym.modelo.Inscripcion;

public interface InscripcionRepository extends JpaRepository<Inscripcion, Long> {

    boolean existsBySocioIdAndActividadId(Long socioId, Long actividadId);
    long countByActividadIdAndEstado(Long actividadId, EstadoInscripcion estado);

    boolean existsBySocioIdAndActividadIdAndEstadoIn(Long socioId, Long actividadId, List<EstadoInscripcion> estados);

    List<Inscripcion> findByActividadIdAndEstadoOrderByFechaInscripcionAsc(Long actividadId, EstadoInscripcion estado);
}