package com.proyecto.ehs_hub;

import com.proyecto.ehs_hub.model.usuario;
import com.proyecto.ehs_hub.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class EhsHubApplication {

    public static void main(String[] args) {
        SpringApplication.run(EhsHubApplication.class, args);
    }

    @Bean
    CommandLineRunner init(UsuarioRepository repository) {
        return args -> {
            if (repository.findByUsername("admin").isEmpty()) {
                usuario admin = new usuario();
                admin.setUsername("admin");
                admin.setPassword("admin123"); // Contraseña temporal
                admin.setNombreCompleto("Administrador EHS");
                admin.setRol(usuario.ADMIN);
                repository.save(admin);
                System.out.println("Usuario admin creado exitosamente.");
            }
        };
    }
}