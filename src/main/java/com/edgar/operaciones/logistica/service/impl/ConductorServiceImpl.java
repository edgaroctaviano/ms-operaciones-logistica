package com.edgar.operaciones.logistica.service.impl;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Example;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.edgar.operaciones.logistica.constantes.Constantes;
import com.edgar.operaciones.logistica.dto.ConductorDto;
import com.edgar.operaciones.logistica.dto.registry.OperacionExitosa;
import com.edgar.operaciones.logistica.exception.EnumMessage;
import com.edgar.operaciones.logistica.exception.GenericException;
import com.edgar.operaciones.logistica.model.Conductor;
import com.edgar.operaciones.logistica.repository.ConductoresRepository;
import com.edgar.operaciones.logistica.service.ConductoresService;

@Service
public class ConductorServiceImpl implements ConductoresService {

	private final ConductoresRepository repo;

	public ConductorServiceImpl(ConductoresRepository repo) {
		super();
		this.repo = repo;
	}

	@Override
	public ResponseEntity<OperacionExitosa> creaConductor(Conductor body) {
		try {

			ConductorDto dto = new ConductorDto(body.nombre(), body.numeroLicencia(), true);
			ConductorDto activo = new ConductorDto(body.numeroLicencia(), true);
			ConductorDto inactivo = new ConductorDto(body.numeroLicencia(), false);
			Example<ConductorDto> exampA = Example.of(activo);
			Example<ConductorDto> exampI = Example.of(inactivo);
			List<ConductorDto> listActivo = repo.findAll(exampA);
			List<ConductorDto> listInativo = repo.findAll(exampI);
			if (listActivo.size() != 0 || listInativo.size() != 0) {
				OperacionExitosa op = new OperacionExitosa(List.of("Conductor con licencia existente"));
				return new ResponseEntity<OperacionExitosa>(op, HttpStatus.OK);
			}
			//
			else {
				OperacionExitosa op = new OperacionExitosa(repo.save(dto));
				return new ResponseEntity<OperacionExitosa>(op, HttpStatus.OK);
			}
		}
		//
		catch (Exception e) {
			throw new GenericException(List.of(e.getMessage()), EnumMessage.E500);
		}
	}

	@Override
	public ResponseEntity<OperacionExitosa> buscaConductor(boolean activo, UUID id) {
		try {

			OperacionExitosa op = null;
			ConductorDto dto = new ConductorDto(activo, id);
			Example<ConductorDto> examp = Example.of(dto);

			List<ConductorDto> list = repo.findAll(examp);

			if (list.size() != 0) {
				op = new OperacionExitosa(list);
				return new ResponseEntity<OperacionExitosa>(op, HttpStatus.OK);
			}

			return new ResponseEntity<OperacionExitosa>(op, HttpStatus.NO_CONTENT);
		}
		//
		catch (Exception e) {
			throw new GenericException(List.of(Constantes.MSJ_500), EnumMessage.E500);
		}
	}

	@Override
	public OperacionExitosa actualizaConductor(UUID id, boolean activo) {
		try {

			if (repo.existsById(id)) {
				Optional<ConductorDto> dto = repo.findById(id);
				dto.get().setActivo(activo);
				repo.save(dto.get());
				return new OperacionExitosa(dto.get());
			}
			//
			else {

				throw new GenericException(List.of(Constantes.MSJ_404), EnumMessage.E404);
			}
		}
		//
		catch (Exception e) {
			throw new GenericException(List.of(Constantes.MSJ_500), EnumMessage.E500);
		}
	}

}
