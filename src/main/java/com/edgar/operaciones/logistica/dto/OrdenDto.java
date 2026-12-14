package com.edgar.operaciones.logistica.dto;

import java.util.UUID;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@Builder
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "Orders")
@EntityListeners(AuditingEntityListener.class)
public class OrdenDto {

	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;

	private String status;

	@NotBlank(message = "Origen no debe estar  vacio")
	private String origin;

	@NotBlank(message = "Destino no debe estar  vacio")
	private String destino;

	@CreatedDate
	private String createdAt;

	@LastModifiedDate
	private String updatedAt;

	public OrdenDto(@NotBlank(message = "Origen no debe estar  vacio") String origin,
			@NotBlank(message = "Destino no debe estar  vacio") String destino) {
		super();
		this.origin = origin;
		this.destino = destino;
	}

	public OrdenDto(UUID id,@NotBlank(message = "Estatus no debe estar  vacio") String status, String createdAt,
			@NotBlank(message = "Origen no debe estar  vacio") String origin,
			@NotBlank(message = "Destino no debe estar  vacio") String destino) {
		super();
		this.id = id;
		this.status = status;
		this.createdAt = createdAt;
		this.origin = origin;
		this.destino = destino;
	}

	public OrdenDto(@NotBlank(message = "Estatus no debe estar  vacio") String status,
			@NotBlank(message = "Origen no debe estar  vacio") String origin,
			@NotBlank(message = "Destino no debe estar  vacio") String destino, String createdAt, String updatedAt) {
		super();
		this.status = status;
		this.origin = origin;
		this.destino = destino;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
	}

}
