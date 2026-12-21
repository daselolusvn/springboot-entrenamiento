package com.desarrollosw.entrenamiento.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.desarrollosw.entrenamiento.model.Persona;
import com.desarrollosw.entrenamiento.repository.PersonaRepository;

import java.util.Optional;

@Service
public class PersonaService {

    @Autowired
    private PersonaRepository personaRepository;

    public Persona obtenerPersona() {
        return new Persona("Sebas", 30);
    }

    public List<Persona> obtenerPersonas() {
        return personaRepository.findAll();
    }

    public Persona crearPersona(Persona persona) {
        return personaRepository.save(persona);
    }
    
    public Optional<Persona> obtenerPersonaPorId(Long id) {
        return personaRepository.findById(id);
    }
    
    
    public Optional<Persona> actualizarPersona(Long id, Persona datos) {
        Optional<Persona> personaExistente = personaRepository.findById(id);

        if (personaExistente.isPresent()) {
            Persona persona = personaExistente.get();
            persona.setNombre(datos.getNombre());
            persona.setEdad(datos.getEdad());

            return Optional.of(personaRepository.save(persona));
        }

        return Optional.empty();
    }
    
    
    public boolean eliminarPersona(Long id) {
        if (personaRepository.existsById(id)) {
            personaRepository.deleteById(id);
            return true;
        }

        return false;
    }
}