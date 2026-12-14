package com.edgar.operaciones.logistica.service;

import java.util.UUID;

import org.springframework.http.ResponseEntity;

import com.edgar.operaciones.logistica.dto.registry.OperacionExitosa;

public interface LogisticaService {
	
	public ResponseEntity<OperacionExitosa> creaLogistica(UUID idConductor, UUID idOrden);

}
