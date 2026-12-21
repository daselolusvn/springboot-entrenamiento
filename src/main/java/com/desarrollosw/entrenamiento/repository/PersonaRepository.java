package com.desarrollosw.entrenamiento.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.desarrollosw.entrenamiento.model.Persona;

public interface PersonaRepository extends JpaRepository<Persona, Long> {
}