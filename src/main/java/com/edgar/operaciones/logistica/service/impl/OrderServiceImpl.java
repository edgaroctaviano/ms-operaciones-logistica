package com.edgar.operaciones.logistica.service.impl;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Example;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.edgar.operaciones.logistica.constantes.Constantes;
import com.edgar.operaciones.logistica.dto.OrdenDto;
import com.edgar.operaciones.logistica.dto.registry.OperacionExitosa;
import com.edgar.operaciones.logistica.exception.EnumMessage;
import com.edgar.operaciones.logistica.exception.GenericException;
import com.edgar.operaciones.logistica.model.Orden;
import com.edgar.operaciones.logistica.repository.OrderRepository;
import com.edgar.operaciones.logistica.service.OrderService;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class OrderServiceImpl implements OrderService {

	private final OrderRepository repo;

	public OrderServiceImpl(OrderRepository repo) {
		this.repo = repo;
	}

	@Override
	public OperacionExitosa crearOrden(Orden dto) {
		try {

			OrdenDto body = new OrdenDto(dto.origen(), dto.destino());
			body.setStatus("CREATED");
			return new OperacionExitosa(repo.save(body));
		} catch (Exception e) {
			throw new GenericException(List.of(e.getMessage()), EnumMessage.E500);
		}
	}

	@Override
	public Object actualizaOrden(UUID id, String estatus) {
		try {

			if (repo.existsById(id)) {
				Optional<OrdenDto> dto = repo.findById(id);
				dto.get().setStatus(estatus);
				repo.save(dto.get());
				return new OperacionExitosa(dto.get());
			} else {

				throw new GenericException(List.of(Constantes.MSJ_404), EnumMessage.E404);
			}
		} catch (Exception e) {
			throw new GenericException(List.of(Constantes.MSJ_500), EnumMessage.E500);
		}
	}

	@Override
	public Object consultaId(UUID id) {
		try {

			if (repo.existsById(id)) {
				Optional<OrdenDto> dto = repo.findById(id);
				return new OperacionExitosa(dto.get());
			} else {

				throw new GenericException(List.of(Constantes.MSJ_404), EnumMessage.E404);
			}
		} catch (Exception e) {
			throw new GenericException(List.of(Constantes.MSJ_500), EnumMessage.E500);
		}
	}

	@Override
	public ResponseEntity<OperacionExitosa> consulta(UUID id, String estatus, String fecha, String origen, String destino) {
		try {
			OrdenDto dto = new OrdenDto(id, estatus, fecha, origen, destino);
			Example<OrdenDto> examp = Example.of(dto);
			List<OrdenDto> lista = repo.findAll(examp);
			
			if(lista.size() != 0) {
				OperacionExitosa op = new OperacionExitosa(lista.get(0));
				return new ResponseEntity<OperacionExitosa>(op, HttpStatus.OK);
			}
			else {

				OperacionExitosa op = new OperacionExitosa();
				return new ResponseEntity<OperacionExitosa>(op, HttpStatus.NO_CONTENT);
			}

		} catch (Exception e) {
			throw new GenericException(List.of(Constantes.MSJ_500), EnumMessage.E500);
		}

	}

}
