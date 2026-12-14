package com.edgar.operaciones.logistica.model;

import jakarta.validation.constraints.NotBlank;

public record Orden(@NotBlank(message = "Origen no debe estar  vacio") String origen,
		@NotBlank(message = "Destino no debe estar  vacio") String destino) {

}
