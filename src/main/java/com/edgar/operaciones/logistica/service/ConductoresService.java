package com.edgar.operaciones.logistica.service;

import java.util.UUID;

import org.springframework.http.ResponseEntity;

import com.edgar.operaciones.logistica.dto.registry.OperacionExitosa;
import com.edgar.operaciones.logistica.model.Conductor;

public interface ConductoresService {
	
	public ResponseEntity<OperacionExitosa> creaConductor (Conductor body);
	
	public ResponseEntity<OperacionExitosa> buscaConductor(boolean activo, UUID id);
	
	public OperacionExitosa actualizaConductor(UUID id, boolean activo);

}
