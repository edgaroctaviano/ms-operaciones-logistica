package com.edgar.operaciones.logistica.service;

import java.util.UUID;

import com.edgar.operaciones.logistica.dto.registry.OperacionExitosa;
import com.edgar.operaciones.logistica.model.Orden;

public interface OrderService {

	public OperacionExitosa crearOrden(Orden dto);

	public Object actualizaOrden(UUID id, String estatus);

	public Object consultaId(UUID id);

	public Object consulta(String estatus, String fecha, String origen, String destino);

}
