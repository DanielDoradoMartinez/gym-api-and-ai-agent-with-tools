package com.demo.gym.repositorio;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.gym.modelo.Socio;

public interface SocioRepository extends JpaRepository<Socio, Long> {
     List<Socio> findByNombre(String nombre);
}