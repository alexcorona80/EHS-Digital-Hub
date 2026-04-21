package com.proyecto.ehs_hub.repository;


import com.proyecto.ehs_hub.model.Accidente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccidenteRepository extends JpaRepository<Accidente, Long> {
    // Aquí podrías agregar métodos para filtrar por número de empleado si lo necesitas
}
