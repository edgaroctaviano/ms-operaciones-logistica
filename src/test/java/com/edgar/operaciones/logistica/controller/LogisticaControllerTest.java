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

import com.edgar.operaciones.logistica.dto.LogisticaDto;
import com.edgar.operaciones.logistica.dto.registry.OperacionExitosa;
import com.edgar.operaciones.logistica.service.LogisticaService;

@ExtendWith(MockitoExtension.class)
public class LogisticaControllerTest {

	@InjectMocks
	public LogisticaController controller;

	@Mock
	public LogisticaService serv;

	@Test
	void creaLogistica() {

		UUID idConductor = UUID.randomUUID();
		UUID idOrden = UUID.randomUUID();

		when(serv.creaLogistica(idConductor, idOrden)).thenReturn(new ResponseEntity<OperacionExitosa>(
				new OperacionExitosa(new LogisticaDto(idConductor, idOrden)), HttpStatus.CREATED));

		controller.asignacionOrdenes(idConductor, idOrden);

	}
	
	@Test
	void estatusLogistica() {

		controller.estatusController();

	}

}
