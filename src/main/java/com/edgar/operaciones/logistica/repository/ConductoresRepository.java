package com.edgar.operaciones.logistica.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.edgar.operaciones.logistica.dto.ConductorDto;

public interface ConductoresRepository extends JpaRepository<ConductorDto, UUID>{

}
