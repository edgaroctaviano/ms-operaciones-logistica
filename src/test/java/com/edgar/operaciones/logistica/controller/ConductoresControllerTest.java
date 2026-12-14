package com.edgar.operaciones.logistica.controller;

import static org.mockito.Mockito.when;

import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.edgar.operaciones.logistica.dto.ConductorDto;
import com.edgar.operaciones.logistica.dto.registry.OperacionExitosa;
import com.edgar.operaciones.logistica.model.Conductor;
import com.edgar.operaciones.logistica.service.ConductoresService;

@ExtendWith(MockitoExtension.class)
public class ConductoresControllerTest {

	@InjectMocks
	public ConductoresController controller;

	@Mock
	public ConductoresService serv;

	@Test
	void actualizaConductorTest() {
		UUID id = UUID.randomUUID();
		boolean activo = false;
		OperacionExitosa op = new OperacionExitosa(new ConductorDto(activo, id));
		when(serv.actualizaConductor(id, activo)).thenReturn(op);
		controller.actualizaConductor(id, activo);
	}

	@Test
	void buscaConductorTest() {
		UUID id = UUID.randomUUID();
		boolean activo = true;
		ResponseEntity<OperacionExitosa> resp = new ResponseEntity<OperacionExitosa>(
				new OperacionExitosa(new ConductorDto(activo, id)), HttpStatus.OK);
		when(serv.buscaConductor(activo, id)).thenReturn(resp);
		controller.buscaConductor(id);
	}

	@Test
	void creaConductorTest() {
		Conductor body = new Conductor("Edgar", "12345");
		ResponseEntity<OperacionExitosa> resp = new ResponseEntity<OperacionExitosa>(
				new OperacionExitosa(new ConductorDto(body.nombre(), body.numeroLicencia(), true)), HttpStatus.OK);
		when(serv.creaConductor(body)).thenReturn(resp);
		controller.creaConductor(body);
	}

}
