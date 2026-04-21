package com.proyecto.ehs_hub.repository;



import com.proyecto.ehs_hub.model.usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<usuario, Long> {
    // Método personalizado para el login que usaremos más adelante
    Optional<usuario> findByUsername(String username);

}