package com.proyecto.ehs_hub.controller;

import com.proyecto.ehs_hub.model.Accidente;
import com.proyecto.ehs_hub.service.AccidenteService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@Controller
@RequestMapping("/accidentes")
public class AccidenteController {

    @Autowired
    private AccidenteService accidenteService;

    // Listar todos los accidentes
    @GetMapping
    public String listarAccidentes(Model model) {
        model.addAttribute("accidentes", accidenteService.listarTodos());
        // Usamos la ruta de la Carpeta accidentes (Opción B)
        return "accidentes/lista";
    }

    // Mostrar formulario para nuevo accidente
    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("accidente", new Accidente());
        return "accidentes/formulario";
    }

    // Guardar accidente (Crear o Actualizar)
    @PostMapping("/guardar")
    public String guardarAccidente(@ModelAttribute("accidente") Accidente accidente) {
        accidenteService.guardar(accidente);
        return "redirect:/accidentes";
    }

    // Editar un accidente existente
    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        Accidente accidente = accidenteService.obtenerPorId(id);
        model.addAttribute("accidente", accidente);
        return "accidentes/formulario";
    }

    // Eliminar un accidente
    @GetMapping("/eliminar/{id}")
    public String eliminarAccidente(@PathVariable Long id) {
        accidenteService.eliminar(id);
        return "redirect:/accidentes";
    }

    // Exportar a CSV para reportes de indicadores (KPIs)
    @GetMapping("/exportar")
    public void exportarCSV(HttpServletResponse response) throws IOException {
        response.setContentType("text/csv");
        response.setHeader("Content-Disposition", "attachment; file=reporte_accidentes_ehs.csv");

        List<Accidente> lista = accidenteService.listarTodos();
        PrintWriter writer = response.getWriter();

        // Cabeceras según tus campos de seguridad industrial
        writer.println("ID,Fecha,Colaborador,Area Anatomica,Severidad,Descripcion");

        for (Accidente a : lista) {
            writer.println(String.format("%d,%s,%s,%s,%s,%s",
                    a.getId(),
                    a.getFechaHoraAccidente(), // <--- Cambia getFecha() por este
                    a.getNombreEmpleado(),      // <--- También verifica si es nombreEmpleado
                    a.getAreaAnatomica(),
                    a.getTipoLesion(),
                    a.getDescripcionAccidente()));
        }
        writer.flush();
        writer.close();
    }
}