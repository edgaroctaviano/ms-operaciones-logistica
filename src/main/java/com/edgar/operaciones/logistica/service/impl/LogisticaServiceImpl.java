package com.edgar.operaciones.logistica.service.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Example;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.edgar.operaciones.logistica.dto.LogisticaDto;
import com.edgar.operaciones.logistica.dto.registry.OperacionExitosa;
import com.edgar.operaciones.logistica.repository.LogisticaRepository;
import com.edgar.operaciones.logistica.service.LogisticaService;

@Service
public class LogisticaServiceImpl implements LogisticaService {

	private final LogisticaRepository repo;
	private final ConductorServiceImpl cond;
	private final OrderServiceImpl ord;

	public LogisticaServiceImpl(LogisticaRepository repo, ConductorServiceImpl cond, OrderServiceImpl ord) {
		this.repo = repo;
		this.cond = cond;
		this.ord = ord;
	}

	@Override
	public ResponseEntity<OperacionExitosa> creaLogistica(UUID idConductor, UUID idOrden) {
		LogisticaDto logis = null;

		ResponseEntity<OperacionExitosa> orden = ord.consulta(idOrden, "CREATED", null, null, null);
		ResponseEntity<OperacionExitosa> conductor = cond.buscaConductor(true, idConductor);

		if (orden.getBody().getResultado() != null && conductor.getBody().getResultado() != null) {

			LogisticaDto dto = new LogisticaDto(idConductor, idOrden);
			Example<LogisticaDto> examp = Example.of(dto);
			List<LogisticaDto> lista = repo.findAll(examp);

			if (lista.size() != 0) {

				OperacionExitosa op = new OperacionExitosa(List.of("Logistica con orden y conductor existente"));
				return new ResponseEntity<OperacionExitosa>(op, HttpStatus.OK);
			}
			//
			else {
				logis = new LogisticaDto(null, null, null, idConductor, idOrden);
				OperacionExitosa op = new OperacionExitosa(repo.save(logis));
				return new ResponseEntity<OperacionExitosa>(op, HttpStatus.CREATED);
			}

		}
		OperacionExitosa op = new OperacionExitosa(
				"No existe el Id de Orden o Id de Conductor que introduciste, favor de validar");
		return new ResponseEntity<OperacionExitosa>(op, HttpStatus.CREATED);

	}

}
