package com.edgar.operaciones.logistica.dto;

import java.util.UUID;

import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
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
@Table(name = "Drivers")
@EntityListeners(AuditingEntityListener.class)
public class ConductorDto {

	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;
	private String nombre;
	private String numeroLicencia;
	private boolean activo;

	public ConductorDto(boolean activo, UUID id) {
		this.activo = activo;
		this.id = id;
	}

	public ConductorDto(String numeroLicencia, boolean activo) {
		this.numeroLicencia = numeroLicencia;
		this.activo = activo;
	}

	public ConductorDto(String nombre, String numeroLicencia, boolean activo) {
		this.nombre = nombre;
		this.numeroLicencia = numeroLicencia;
		this.activo = activo;
	}

}
