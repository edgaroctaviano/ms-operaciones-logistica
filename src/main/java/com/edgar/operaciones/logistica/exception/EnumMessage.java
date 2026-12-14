package com.edgar.operaciones.logistica.exception;

import org.springframework.http.HttpStatus;

import lombok.Getter;

@Getter
public enum EnumMessage {

	E400(HttpStatus.BAD_REQUEST.value() + ".", EnumMessage.E400_MENSAJE, HttpStatus.BAD_REQUEST),

	E401(HttpStatus.UNAUTHORIZED.value() + ".", EnumMessage.E401_MENSAJE, HttpStatus.UNAUTHORIZED),

	E404(HttpStatus.NOT_FOUND.value() + ".", EnumMessage.E404_MENSAJE, HttpStatus.NOT_FOUND),

	E500(HttpStatus.INTERNAL_SERVER_ERROR.value() + ".", EnumMessage.E500_MENSAJE, HttpStatus.INTERNAL_SERVER_ERROR);

	public static final String E401_MENSAJE = "No autorizado.";
	public static final String E400_MENSAJE = "Solicitud invalida.";
	public static final String E404_MENSAJE = "Información no encontrada, favor de validar.";
	public static final String E500_MENSAJE = "Problema interno en el servidor, favor de validar.";
	private final String codigo;
	private final String mensaje;
	private final HttpStatus httpStatus;

	EnumMessage(String codigo, String mensaje, HttpStatus httpStatus) {

		this.codigo = codigo;
		this.mensaje = mensaje;
		this.httpStatus = httpStatus;
	}

}
