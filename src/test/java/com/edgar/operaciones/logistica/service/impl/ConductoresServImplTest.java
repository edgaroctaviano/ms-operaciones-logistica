package com.edgar.operaciones.logistica.service.impl;

import static org.mockito.Mockito.when;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Example;

import com.edgar.operaciones.logistica.dto.ConductorDto;
import com.edgar.operaciones.logistica.exception.GenericException;
import com.edgar.operaciones.logistica.model.Conductor;
import com.edgar.operaciones.logistica.repository.ConductoresRepository;

@ExtendWith(MockitoExtension.class)
public class ConductoresServImplTest {

	@InjectMocks
	public ConductorServiceImpl serv;

	@Mock
	public ConductoresRepository repo;

	@Test
	void conductorActivoTest() {
		Conductor body = new Conductor("Edgar", "12345");

		ConductorDto activo = new ConductorDto(body.numeroLicencia(), true);
		ConductorDto inactivo = new ConductorDto(body.numeroLicencia(), false);
		Example<ConductorDto> exampA = Example.of(activo);
		Example<ConductorDto> exampI = Example.of(inactivo);
		ConductorDto activoDto = new ConductorDto(UUID.randomUUID(), "Edgar", "12345", false);
		List<ConductorDto> listActivo = new ArrayList<>();
		listActivo.add(activoDto);
		List<ConductorDto> listInactivo = new ArrayList<>();
		when(repo.findAll(exampA)).thenReturn(listActivo);
		when(repo.findAll(exampI)).thenReturn(listInactivo);

		serv.creaConductor(body);
	}

	@Test
	void conductorInactivoTest() {
		Conductor body = new Conductor("Edgar", "12345");

		ConductorDto activo = new ConductorDto(body.numeroLicencia(), true);
		ConductorDto inactivo = new ConductorDto(body.numeroLicencia(), false);
		Example<ConductorDto> exampA = Example.of(activo);
		Example<ConductorDto> exampI = Example.of(inactivo);
		ConductorDto inactivoDto = new ConductorDto(UUID.randomUUID(), "Edgar", "12345", false);
		List<ConductorDto> listActivo = new ArrayList<>();
		List<ConductorDto> listInactivo = new ArrayList<>();
		listInactivo.add(inactivoDto);
		when(repo.findAll(exampA)).thenReturn(listActivo);
		when(repo.findAll(exampI)).thenReturn(listInactivo);

		serv.creaConductor(body);
	}

	@Test
	void conductorCreaTest() {
		Conductor body = new Conductor("Edgar", "12345");

		ConductorDto dto = new ConductorDto(body.nombre(), body.numeroLicencia(), true);
		ConductorDto activo = new ConductorDto(body.numeroLicencia(), true);
		ConductorDto inactivo = new ConductorDto(body.numeroLicencia(), false);
		Example<ConductorDto> exampA = Example.of(activo);
		Example<ConductorDto> exampI = Example.of(inactivo);
		List<ConductorDto> listActivo = new ArrayList<>();
		List<ConductorDto> listInactivo = new ArrayList<>();
		when(repo.findAll(exampA)).thenReturn(listActivo);
		when(repo.findAll(exampI)).thenReturn(listInactivo);

		when(repo.save(dto)).thenReturn(dto);

		serv.creaConductor(body);
	}

	@Test
	void conductorBuscaTest() {
		UUID id = UUID.randomUUID();
		ConductorDto body = new ConductorDto(true, id);
		Example<ConductorDto> examp = Example.of(body);

		ConductorDto activoDto = new ConductorDto(id, "Edgar", "12345", true);
		List<ConductorDto> listActivo = new ArrayList<>();
		listActivo.add(activoDto);
		when(repo.findAll(examp)).thenReturn(listActivo);

		serv.buscaConductor(true, id);
	}

	@Test
	void conductorBusca0Test() {
		UUID id = UUID.randomUUID();
		ConductorDto body = new ConductorDto(true, id);
		Example<ConductorDto> examp = Example.of(body);

		List<ConductorDto> listActivo = new ArrayList<>();
		when(repo.findAll(examp)).thenReturn(listActivo);

		serv.buscaConductor(true, id);
	}

	@Test
	void conductorActualizaTest() {
		UUID id = UUID.randomUUID();

		ConductorDto activoDto = new ConductorDto(id, "Edgar", "12345", true);
		Optional<ConductorDto> listActivo = Optional.of(activoDto);
		when(repo.existsById(id)).thenReturn(true);
		when(repo.findById(id)).thenReturn(listActivo);

		serv.actualizaConductor(id, false);
	}

	@Test
	void conductorCreaExcepTest() {
		Conductor body = new Conductor("Edgar", "12345");

		ConductorDto activo = new ConductorDto(body.numeroLicencia(), true);
		ConductorDto inactivo = new ConductorDto(body.numeroLicencia(), false);
		Example<ConductorDto> exampA = Example.of(activo);
		Example<ConductorDto> exampI = Example.of(inactivo);
		when(repo.findAll(exampA)).thenReturn(null);
		when(repo.findAll(exampI)).thenReturn(null);

		assertThrows(GenericException.class, () -> {
			serv.creaConductor(body);
		});
	}

	@Test
	void conductorBuscaExcepTest() {
		UUID id = UUID.randomUUID();
		ConductorDto body = new ConductorDto(true, id);
		Example<ConductorDto> examp = Example.of(body);

		ConductorDto activoDto = new ConductorDto(id, "Edgar", "12345", true);
		List<ConductorDto> listActivo = new ArrayList<>();
		listActivo.add(activoDto);
		when(repo.findAll(examp)).thenReturn(null);

		assertThrows(GenericException.class, () -> {
			serv.buscaConductor(true, id);
		});
	}

	@Test
	void conductorActualizaExcepTest() {
		UUID id = UUID.randomUUID();

		when(repo.existsById(id)).thenReturn(true);
		when(repo.findById(id)).thenReturn(null);

		assertThrows(GenericException.class, () -> {
			serv.actualizaConductor(id, false);
		});
	}

	@Test
	void conductorActualiza404Test() {
		UUID id = UUID.randomUUID();

		when(repo.existsById(id)).thenReturn(false);

		assertThrows(GenericException.class, () -> {
			serv.actualizaConductor(id, false);
		});
	}

}
