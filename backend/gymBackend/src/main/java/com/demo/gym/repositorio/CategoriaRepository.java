package com.demo.gym.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.gym.modelo.Categoria;

import java.util.Optional;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

    Optional<Categoria> findByNombre(String nombre);
}