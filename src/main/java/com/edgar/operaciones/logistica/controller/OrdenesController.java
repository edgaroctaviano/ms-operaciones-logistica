package com.edgar.operaciones.logistica.controller;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.edgar.operaciones.logistica.dto.registry.OperacionExitosa;
import com.edgar.operaciones.logistica.model.Orden;
import com.edgar.operaciones.logistica.service.OrderService;

import jakarta.validation.Valid;
import jakarta.websocket.server.PathParam;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/operaciones-logistica/ordenes")
@Slf4j
public class OrdenesController {

	private final OrderService service;

	public OrdenesController(OrderService service) {
		super();
		this.service = service;
	}

	@PostMapping
	public ResponseEntity<OperacionExitosa> creaOrden(@Valid @RequestBody Orden dto) {

		return new ResponseEntity<OperacionExitosa>(service.crearOrden(dto), HttpStatus.CREATED);
	}

	@PutMapping("/crear/{id}")
	public Object actualizaOrden(@PathVariable UUID id) {

		return service.actualizaOrden(id, "CREATED");
	}

	@PutMapping("/transito/{id}")
	public Object transitoOrden(@PathVariable UUID id) {

		return service.actualizaOrden(id, "IN_TRANSIT");
	}

	@PutMapping("/entrega/{id}")
	public Object entregaOrden(@PathVariable UUID id) {

		return service.actualizaOrden(id, "DELIVERED");
	}

	@PutMapping("/cancelar/{id}")
	public Object cancelaOrden(@PathVariable UUID id) {

		return service.actualizaOrden(id, "CANCELLED");
	}

	@GetMapping("/{id}")
	public Object consultaOrden(@PathVariable UUID id) {

		return service.consultaId(id);
	}

	@GetMapping
	public Object consultaOrdenFiltros(@PathParam(value="id") UUID id, @PathParam(value = "status") String estatus, @PathParam(value = "fecha") String fecha,
			@PathParam(value = "origen") String origen, @PathParam(value = "destino") String destino) {

		return service.consulta(null,estatus, fecha, origen, destino);
	}

}
