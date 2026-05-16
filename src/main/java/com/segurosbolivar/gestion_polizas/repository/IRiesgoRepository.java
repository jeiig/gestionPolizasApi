package com.segurosbolivar.gestion_polizas.repository;

import com.segurosbolivar.gestion_polizas.entity.RiesgoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IRiesgoRepository extends JpaRepository<RiesgoEntity, Long> {
}
