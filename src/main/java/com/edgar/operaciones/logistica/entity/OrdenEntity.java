package com.edgar.operaciones.logistica.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;



public class OrdenEntity {

	private Integer id;
	@Valid
	@NotBlank
	private String status;
	@Valid
	@NotBlank
	private String origin;
	@Valid
	@NotBlank
	private String destino;
	
	private String createdAt;

	private String updatedAt;

}
