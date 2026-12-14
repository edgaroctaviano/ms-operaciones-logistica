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
@Table(name = "Logistic")
@EntityListeners(AuditingEntityListener.class)
public class LogisticaDto {
	

	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;
	
	private String pdf;
	
	private String imagen;
	
	private UUID idConductor;
	
	private UUID idOrden;
	
	public LogisticaDto (UUID idConductor, UUID idOrden) {
		this.idConductor = idConductor;
		this.idOrden = idOrden;
	}

}
