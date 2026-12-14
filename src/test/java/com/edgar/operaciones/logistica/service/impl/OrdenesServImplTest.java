package com.edgar.operaciones.logistica.service.impl;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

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

import com.edgar.operaciones.logistica.dto.OrdenDto;
import com.edgar.operaciones.logistica.exception.GenericException;
import com.edgar.operaciones.logistica.model.Orden;
import com.edgar.operaciones.logistica.repository.OrderRepository;

@ExtendWith(MockitoExtension.class)
public class OrdenesServImplTest {

	@InjectMocks
	public OrderServiceImpl serv;

	@Mock
	public OrderRepository repo;

	@Test
	void crearOrdenTest() {
		Orden body = new Orden("puebla", "cdmx");
		OrdenDto dto = new OrdenDto(null, "CREATED", body.origen(), body.destino(), null, null);
		when(repo.save(dto)).thenReturn(dto);

		serv.crearOrden(body);
	}

	@Test
	void actualizaOrdenTest() {
		UUID id = UUID.randomUUID();
		Orden body = new Orden("puebla", "cdmx");
		OrdenDto dto = new OrdenDto(null, "CREATED", body.origen(), body.destino(), null, null);
		Optional<OrdenDto> op = Optional.of(dto);
		when(repo.findById(id)).thenReturn(op);

		when(repo.existsById(id)).thenReturn(true);

		when(repo.save(dto)).thenReturn(dto);

		serv.actualizaOrden(id, "CANCELED");
	}

	@Test
	void actualizaOrdenExistTest() {
		UUID id = UUID.randomUUID();
		when(repo.existsById(id)).thenReturn(false);

		assertThrows(GenericException.class, () -> {
			serv.actualizaOrden(id, "CANCELED");
		});
	}

	@Test
	void consultaIdTest() {
		UUID id = UUID.randomUUID();

		Orden body = new Orden("puebla", "cdmx");
		OrdenDto dto = new OrdenDto(id, "CREATED", body.origen(), body.destino(), null, null);
		Optional<OrdenDto> op = Optional.of(dto);
		when(repo.existsById(id)).thenReturn(true);
		when(repo.findById(id)).thenReturn(op);

		serv.consultaId(id);
	}
	
	@Test
	void consultaIdNonTest() {
		UUID id = UUID.randomUUID();

		Orden body = new Orden("puebla", "cdmx");
		OrdenDto dto = new OrdenDto(id, "CREATED", body.origen(), body.destino(), null, null);
		Optional<OrdenDto> op = Optional.of(dto);
		when(repo.existsById(id)).thenReturn(false);

		
		assertThrows(GenericException.class, () -> {
			serv.consultaId(id);
		});
	}
	
	@Test
	void consultaTest() {
		UUID id = UUID.randomUUID();
		String estatus = null, fecha=null, origen=null, destino=null;
		

		OrdenDto dto = new OrdenDto(id, estatus, fecha, origen, destino);
		Example<OrdenDto> examp = Example.of(dto);
		List<OrdenDto> lista = new ArrayList<>();
		lista.add(dto);
		when(repo.findAll(examp)).thenReturn(lista);

		serv.consulta(id, estatus, fecha, origen, destino);
	}
	
	@Test
	void consultaNonTest() {
		UUID id = UUID.randomUUID();
		String estatus = null, fecha=null, origen=null, destino=null;
		

		OrdenDto dto = new OrdenDto(id, estatus, fecha, origen, destino);
		Example<OrdenDto> examp = Example.of(dto);
		List<OrdenDto> lista = new ArrayList<>();
		when(repo.findAll(examp)).thenReturn(lista);

		serv.consulta(id, estatus, fecha, origen, destino);
	}
	
	@Test
	void consultaNullTest() {
		UUID id = UUID.randomUUID();
		String estatus = null, fecha=null, origen=null, destino=null;
		

		OrdenDto dto = new OrdenDto(id, estatus, fecha, origen, destino);
		Example<OrdenDto> examp = Example.of(dto);
		List<OrdenDto> lista = new ArrayList<>();
		when(repo.findAll(examp)).thenReturn(null);

		assertThrows(GenericException.class, () -> {
			serv.consulta(id, estatus, fecha, origen, destino);
		});
	}

}
