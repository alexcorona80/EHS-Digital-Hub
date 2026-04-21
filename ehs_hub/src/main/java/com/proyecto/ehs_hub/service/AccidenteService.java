package com.proyecto.ehs_hub.service;

import com.proyecto.ehs_hub.model.Accidente;
import com.proyecto.ehs_hub.repository.AccidenteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class AccidenteService {

    @Autowired
    private AccidenteRepository accidenteRepository;

    public List<Accidente> listarTodos() {
        return accidenteRepository.findAll();
    }

    public void guardar(Accidente accidente) {
        accidenteRepository.save(accidente);
    }

    public Accidente obtenerPorId(Long id) {
        Optional<Accidente> optional = accidenteRepository.findById(id);
        return optional.orElseThrow(() -> new RuntimeException("No se encontró el accidente"));
    }

    public void eliminar(Long id) {
        accidenteRepository.deleteById(id);
    }
}