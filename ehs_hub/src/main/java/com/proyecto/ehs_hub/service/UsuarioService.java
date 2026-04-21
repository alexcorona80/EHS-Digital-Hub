package com.proyecto.ehs_hub.service;

import com.proyecto.ehs_hub.model.usuario;
import com.proyecto.ehs_hub.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    public void guardar(usuario usuario) {
        // En el futuro aquí encriptaremos la contraseña
        usuarioRepository.save(usuario);
    }

    public List<usuario> listarTodos() {
        return usuarioRepository.findAll();
    }
}