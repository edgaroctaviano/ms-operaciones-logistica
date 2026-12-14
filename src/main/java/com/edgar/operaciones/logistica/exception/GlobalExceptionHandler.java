package com.edgar.operaciones.logistica.exception;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.edgar.operaciones.logistica.dto.registry.OperacionExitosa;

@ControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(value = { MethodArgumentNotValidException.class })
	public ResponseEntity<OperacionExitosa> handleValidation(MethodArgumentNotValidException ex) {
		OperacionExitosa op = new OperacionExitosa(EnumMessage.E400,
				List.of(ex.getBindingResult().getFieldError().getDefaultMessage()));
		return new ResponseEntity<>(op, EnumMessage.E400.getHttpStatus());
	}

	@ExceptionHandler(value = { GenericException.class })
	public ResponseEntity<OperacionExitosa> handleValidation(GenericException ex) {

		OperacionExitosa op = new OperacionExitosa(ex.getEnumMensajes(), ex.getDetalles());
		return new ResponseEntity<>(op, ex.getEnumMensajes().getHttpStatus());
	}

}
