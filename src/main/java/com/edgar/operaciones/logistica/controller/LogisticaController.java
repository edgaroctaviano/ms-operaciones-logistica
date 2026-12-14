package com.edgar.operaciones.logistica.controller;

import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.edgar.operaciones.logistica.dto.registry.OperacionExitosa;
import com.edgar.operaciones.logistica.service.LogisticaService;

import jakarta.websocket.server.PathParam;

@RestController
@RequestMapping("/operaciones-logistica")
@CrossOrigin
public class LogisticaController {

	private final LogisticaService serv;

	public LogisticaController(LogisticaService serv) {
		this.serv = serv;
	}

	@GetMapping("/estatus")
	public Object estatusController() {
		return new OperacionExitosa();
	}

	@PostMapping("/asignaciones")
	public ResponseEntity<OperacionExitosa> asignacionOrdenes(@PathParam(value = "idConductor") UUID idConductor,
			@PathParam(value = "idOrden") UUID idOrden) {

		return serv.creaLogistica(idConductor, idOrden);
	}

}
