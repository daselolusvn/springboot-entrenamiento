package com.desarrollosw.entrenamiento.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.desarrollosw.entrenamiento.model.Persona;
import com.desarrollosw.entrenamiento.service.PersonaService;

import java.util.List;

import java.util.Optional;

import org.springframework.web.bind.annotation.PathVariable;

@RestController
public class InicioController {
	
	private final PersonaService personaService;

	@GetMapping("/")
	public String inicio() {
		return "Aplicación Spring Boot funcionando";
	}

	@GetMapping("/saludo")
	public String saludo() {
		return "Hola, estamos aprendiendo Spring Boot";
	}

	@GetMapping("/saludo-personalizado")
	public String saludoPersonalizado(@RequestParam String nombre) {
		return "Hola, " + nombre + ". Bienvenido a Spring Boot";
	}
	
	@GetMapping("/persona")
	public Persona obtenerPersona() {
	    return personaService.obtenerPersona();
	}
	
	@GetMapping("/personas")
	public List<Persona> obtenerPersonas() {
	    return personaService.obtenerPersonas();
	}
	
	
	@PostMapping("/personas")
	public ResponseEntity<Persona> crearPersona(@RequestBody Persona persona) {
	    Persona personaCreada = personaService.crearPersona(persona);

	    return ResponseEntity
	            .status(HttpStatus.CREATED)
	            .body(personaCreada);
	}
	

	public InicioController(PersonaService personaService) {
	    this.personaService = personaService;
	}
	
	@GetMapping("/personas/{id}")
	public ResponseEntity<Persona> obtenerPersonaPorId(@PathVariable Long id) {
	    Optional<Persona> persona = personaService.obtenerPersonaPorId(id);

	    if (persona.isPresent()) {
	        return ResponseEntity.ok(persona.get());
	    }

	    return ResponseEntity.notFound().build();
	}
	
	
	@PutMapping("/personas/{id}")
	public ResponseEntity<Persona> actualizarPersona(
	        @PathVariable Long id,
	        @RequestBody Persona datos) {

	    Optional<Persona> personaActualizada =
	            personaService.actualizarPersona(id, datos);

	    if (personaActualizada.isPresent()) {
	        return ResponseEntity.ok(personaActualizada.get());
	    }

	    return ResponseEntity.notFound().build();
	}
	
	
	@DeleteMapping("/personas/{id}")
	public ResponseEntity<Void> eliminarPersona(@PathVariable Long id) {
	    boolean eliminado = personaService.eliminarPersona(id);

	    if (eliminado) {
	        return ResponseEntity.noContent().build();
	    }

	    return ResponseEntity.notFound().build();
	}
}