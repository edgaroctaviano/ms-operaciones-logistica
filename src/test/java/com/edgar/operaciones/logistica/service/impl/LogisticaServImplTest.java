package com.edgar.operaciones.logistica.service.impl;

import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Example;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.edgar.operaciones.logistica.dto.ConductorDto;
import com.edgar.operaciones.logistica.dto.LogisticaDto;
import com.edgar.operaciones.logistica.dto.OrdenDto;
import com.edgar.operaciones.logistica.dto.registry.OperacionExitosa;
import com.edgar.operaciones.logistica.repository.LogisticaRepository;

@ExtendWith(MockitoExtension.class)
public class LogisticaServImplTest {

	@InjectMocks
	public LogisticaServiceImpl serv;

	@Mock
	public LogisticaRepository repo;
	@Mock
	public ConductorServiceImpl cond;
	@Mock
	public OrderServiceImpl ord;

	@Test
	void creaLogisticaTest() {

		UUID idConductor, idOrden;
		idConductor = UUID.randomUUID();
		idOrden = UUID.randomUUID();

		OrdenDto ordenDto = new OrdenDto(idOrden, "CREATED", "Puebla", "CDMX", "12/12/2026", "12/12/2026");
		OperacionExitosa opO = new OperacionExitosa(ordenDto);
		ResponseEntity<OperacionExitosa> orden = new ResponseEntity<OperacionExitosa>(opO, HttpStatus.OK);
		when(ord.consulta(idOrden, "CREATED", null, null, null)).thenReturn(orden);

		ConductorDto conductorDto = new ConductorDto("Edgar", "12345", true);
		OperacionExitosa opC = new OperacionExitosa(conductorDto);
		ResponseEntity<OperacionExitosa> conductor = new ResponseEntity<OperacionExitosa>(opC, HttpStatus.OK);
		when(cond.buscaConductor(true, idConductor)).thenReturn(conductor);

		serv.creaLogistica(idConductor, idOrden);
	}

	@Test
	void creaLogisticaExisteTest() {

		UUID idConductor, idOrden;
		idConductor = UUID.randomUUID();
		idOrden = UUID.randomUUID();

		OrdenDto ordenDto = new OrdenDto(idOrden, "CREATED", "Puebla", "CDMX", "12/12/2026", "12/12/2026");
		OperacionExitosa opO = new OperacionExitosa(ordenDto);
		ResponseEntity<OperacionExitosa> orden = new ResponseEntity<OperacionExitosa>(opO, HttpStatus.OK);
		when(ord.consulta(idOrden, "CREATED", null, null, null)).thenReturn(orden);

		ConductorDto conductorDto = new ConductorDto("Edgar", "12345", true);
		OperacionExitosa opC = new OperacionExitosa(conductorDto);
		ResponseEntity<OperacionExitosa> conductor = new ResponseEntity<OperacionExitosa>(opC, HttpStatus.OK);
		when(cond.buscaConductor(true, idConductor)).thenReturn(conductor);

		LogisticaDto dto = new LogisticaDto(idConductor, idOrden);
		Example<LogisticaDto> examp = Example.of(dto);
		List<LogisticaDto> lista = new ArrayList<>();
		lista.add(dto);
		when(repo.findAll(examp)).thenReturn(lista);

		serv.creaLogistica(idConductor, idOrden);
	}


	@Test
	void creaLogisticaNoExisteTest() {

		UUID idConductor, idOrden;
		idConductor = UUID.randomUUID();
		idOrden = UUID.randomUUID();

		OperacionExitosa opO = new OperacionExitosa();
		ResponseEntity<OperacionExitosa> orden = new ResponseEntity<OperacionExitosa>(opO, HttpStatus.OK);
		when(ord.consulta(idOrden, "CREATED", null, null, null)).thenReturn(orden);

		OperacionExitosa opC = new OperacionExitosa();
		ResponseEntity<OperacionExitosa> conductor = new ResponseEntity<OperacionExitosa>(opC, HttpStatus.OK);
		when(cond.buscaConductor(true, idConductor)).thenReturn(conductor);

		serv.creaLogistica(idConductor, idOrden);
	}

}
