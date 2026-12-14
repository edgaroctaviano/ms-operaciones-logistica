package com.edgar.operaciones.logistica.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.edgar.operaciones.logistica.dto.registry.OperacionExitosa;

@RestController
@RequestMapping("/operaciones-logistica")
@CrossOrigin
public class LogisticaController {

	public LogisticaController() {

	}

	@GetMapping("/estatus")
	public Object estatusController() {
		return new OperacionExitosa();
	}

}
