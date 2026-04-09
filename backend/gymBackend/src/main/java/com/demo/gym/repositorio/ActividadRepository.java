package com.demo.gym.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.gym.modelo.Actividad;

public interface ActividadRepository extends JpaRepository<Actividad, Long> {
}