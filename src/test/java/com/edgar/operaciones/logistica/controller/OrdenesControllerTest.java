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

import com.edgar.operaciones.logistica.dto.OrdenDto;
import com.edgar.operaciones.logistica.dto.registry.OperacionExitosa;
import com.edgar.operaciones.logistica.model.Orden;
import com.edgar.operaciones.logistica.service.OrderService;

@ExtendWith(MockitoExtension.class)
public class OrdenesControllerTest {

	@InjectMocks
	public OrdenesController controller;

	@Mock
	public OrderService serv;

	@Test
	void creaOrden() {
		Orden body = new Orden("puebla", "cdmx");

		when(serv.crearOrden(body)).thenReturn(new OperacionExitosa(new OrdenDto(body.origen(), body.destino())));

		controller.creaOrden(body);
	}

	@Test
	void actualizaOrden() {
		UUID id = UUID.randomUUID();

		when(serv.actualizaOrden(id, "CREATED")).thenReturn(
				new OperacionExitosa(new OrdenDto(id, "CREATED", "puebla", "cdmx", "12/12/2026", "12/12/2026")));

		controller.actualizaOrden(id);
	}

	@Test
	void transitoOrden() {
		UUID id = UUID.randomUUID();

		when(serv.actualizaOrden(id, "IN_TRANSIT")).thenReturn(
				new OperacionExitosa(new OrdenDto(id, "IN_TRANSIT", "puebla", "cdmx", "12/12/2026", "12/12/2026")));

		controller.transitoOrden(id);
	}

	@Test
	void entregaOrden() {
		UUID id = UUID.randomUUID();

		when(serv.actualizaOrden(id, "DELIVERED")).thenReturn(
				new OperacionExitosa(new OrdenDto(id, "DELIVERED", "puebla", "cdmx", "12/12/2026", "12/12/2026")));

		controller.entregaOrden(id);
	}

	@Test
	void cancelaOrden() {
		UUID id = UUID.randomUUID();

		when(serv.actualizaOrden(id, "CANCELLED")).thenReturn(
				new OperacionExitosa(new OrdenDto(id, "CANCELLED", "puebla", "cdmx", "12/12/2026", "12/12/2026")));

		controller.cancelaOrden(id);
	}

	@Test
	void consultaOrden() {
		UUID id = UUID.randomUUID();

		when(serv.consultaId(id)).thenReturn(
				new OperacionExitosa(new OrdenDto(id, "CREATED", "puebla", "cdmx", "12/12/2026", "12/12/2026")));

		controller.consultaOrden(id);
	}

	@Test
	void consultaFiltrosOrden() {
		UUID id = UUID.randomUUID();

		when(serv.consulta(id, null, null, null, null)).thenReturn(new ResponseEntity<OperacionExitosa>(
				new OperacionExitosa(new OrdenDto(id, "CREATED", "puebla", "cdmx", "12/12/2026", "12/12/2026")),
				HttpStatus.OK));

		controller.consultaOrdenFiltros(id, null, null, null, null);
	}

}
