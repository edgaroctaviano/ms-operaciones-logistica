package com.edgar.operaciones.logistica.controller;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.edgar.operaciones.logistica.dto.registry.OperacionExitosa;
import com.edgar.operaciones.logistica.model.Conductor;
import com.edgar.operaciones.logistica.service.ConductoresService;

import jakarta.websocket.server.PathParam;

@RestController
@RequestMapping("/operaciones-logistica/conductores")
@CrossOrigin
public class ConductoresController {

	private final ConductoresService serv;

	public ConductoresController(ConductoresService serv) {
		super();
		this.serv = serv;
	}

	@PostMapping
	public ResponseEntity<OperacionExitosa> creaConductor(@RequestBody Conductor body) {

		return serv.creaConductor(body);

	}

	@GetMapping("/activos")
	public ResponseEntity<OperacionExitosa> creaConductor(@PathParam(value="id") UUID id) {

		return serv.buscaConductor(true, id);
	}

	@PutMapping("/{id}")
	public ResponseEntity<OperacionExitosa> actualizaConductor(@PathVariable UUID id,
			@PathParam(value = "ativo") boolean activo) {

		return new ResponseEntity<OperacionExitosa>(serv.actualizaConductor(id, activo), HttpStatus.OK);
	}

}
