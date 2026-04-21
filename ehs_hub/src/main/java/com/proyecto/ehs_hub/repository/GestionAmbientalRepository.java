package com.proyecto.ehs_hub.repository;

import com.proyecto.ehs_hub.model.GestionAmbiental;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GestionAmbientalRepository extends JpaRepository<GestionAmbiental, Long> {
}