package com.edgar.operaciones.logistica.service;

import java.util.UUID;

import org.springframework.http.ResponseEntity;

import com.edgar.operaciones.logistica.dto.registry.OperacionExitosa;
import com.edgar.operaciones.logistica.model.Orden;

public interface OrderService {

	public OperacionExitosa crearOrden(Orden dto);

	public Object actualizaOrden(UUID id, String estatus);

	public Object consultaId(UUID id);

	public ResponseEntity<OperacionExitosa> consulta(UUID id, String estatus, String fecha, String origen, String destino);

}
