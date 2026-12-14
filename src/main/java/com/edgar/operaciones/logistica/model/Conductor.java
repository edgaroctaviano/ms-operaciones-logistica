package com.edgar.operaciones.logistica.model;

import jakarta.validation.constraints.NotBlank;

public record Conductor(@NotBlank(message = "Nombre no debe estar  vacio") String nombre,
		@NotBlank(message = "Numero de licencia no debe estar  vacio") String numeroLicencia) {

}
