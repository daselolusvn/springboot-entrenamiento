package com.desarrollosw.entrenamiento.exception;

public class PersonaNoEncontradaException extends RuntimeException {

    /**
	 * 
	 */
	private static final long serialVersionUID = -2373641111700495743L;

	public PersonaNoEncontradaException(Long id) {
        super("No existe una persona con el id: " + id);
    }
}