package com.edgar.operaciones.logistica.dto.registry;

import java.util.ArrayList;
import java.util.List;

import com.edgar.operaciones.logistica.exception.EnumMessage;
import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Builder
@Setter
@Getter
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class OperacionExitosa {

	private String mensaje;
	private Object resultado;
	private List<String> detalles;
	private EnumMessage enumHttpMensajes;

	public OperacionExitosa() {
		this.mensaje = "Operacion Exitosa";
	}

	public OperacionExitosa(Object resultado) {
		this.mensaje = "Operacion Exitosa";
		this.resultado = resultado;
	}

	public OperacionExitosa(EnumMessage enumHttpMensajes, List<String> detalles) {

		this.mensaje = enumHttpMensajes.getMensaje();
		this.detalles = new ArrayList<>(detalles);
	}
}
