package com.edgar.operaciones.logistica.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.edgar.operaciones.logistica.dto.registry.OperacionExitosa;
import com.edgar.operaciones.logistica.model.Conductor;

@RestController
@RequestMapping("/operaciones-logistica/conductores")
@CrossOrigin
public class ConductoresController {
	
	@PostMapping
	public ResponseEntity<OperacionExitosa> creaConductor(@RequestBody Conductor body) {
		
		
		return null;
		
	}

}
