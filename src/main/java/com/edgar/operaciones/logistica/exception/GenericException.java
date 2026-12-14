package com.edgar.operaciones.logistica.exception;

import java.util.ArrayList;
import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@RequiredArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class GenericException extends RuntimeException {

	private static final long serialVersionUID = 1L;
	private final EnumMessage enumMensajes;
	private final List<String> detalles;

	public GenericException(List<String> detalles, EnumMessage enumMensajes) {

		super(detalles.get(0));
		this.detalles = new ArrayList<>(detalles);
		this.enumMensajes = enumMensajes;
	}
}
