package com.desarrollosw.entrenamiento.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ErrorResponse> manejarValidaciones(MethodArgumentNotValidException exception) {

		Map<String, String> errores = new HashMap<>();

		exception.getBindingResult().getFieldErrors()
				.forEach(error -> errores.put(error.getField(), error.getDefaultMessage()));

		ErrorResponse respuesta = new ErrorResponse(LocalDateTime.now(), HttpStatus.BAD_REQUEST.value(),
				"Error de validación", errores);

		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(respuesta);
	}

	@ExceptionHandler(PersonaNoEncontradaException.class)
	public ResponseEntity<ErrorResponse> manejarPersonaNoEncontrada(PersonaNoEncontradaException exception) {

		ErrorResponse respuesta = new ErrorResponse(LocalDateTime.now(), HttpStatus.NOT_FOUND.value(),
				exception.getMessage(), null);

		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(respuesta);
	}
}