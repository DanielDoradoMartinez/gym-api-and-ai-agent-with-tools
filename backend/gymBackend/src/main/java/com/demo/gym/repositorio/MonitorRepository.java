package com.demo.gym.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.gym.modelo.Monitor;

import java.util.Optional;

public interface MonitorRepository extends JpaRepository<Monitor, Long> {

    Optional<Monitor> findByDni(String dni);

    Optional<Monitor> findByNick(String nick);
}