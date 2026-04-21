package com.proyecto.ehs_hub.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.proyecto.ehs_hub.model.GestionAmbiental;
import com.proyecto.ehs_hub.repository.GestionAmbientalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Controller
@RequestMapping("/documentos")
public class ArchivoController {

    @Autowired
    private GestionAmbientalRepository ambientalRepository;

    // Directorio donde se guardan los archivos subidos
    private String UPLOAD_DIR = "uploads/";

    @GetMapping
    public String mostrarSubida() {
        return "accidentes/subir_xml";
    }

    @PostMapping("/subir")
    public String subirArchivo(@RequestParam("archivo") MultipartFile file, Model model) {
        if (file.isEmpty()) {
            model.addAttribute("mensaje", "Por favor selecciona un archivo XML.");
            return "accidentes/subir_xml";
        }

        try {
            // 1. Crear carpeta uploads si no existe
            Path uploadPath = Paths.get(UPLOAD_DIR);
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            // 2. Guardar el archivo físicamente
            Path path = Paths.get(UPLOAD_DIR + file.getOriginalFilename());
            Files.write(path, file.getBytes());

            // 3. Ejecutar Python con la ruta absoluta del XML
            String rutaAbsolutaXml = path.toAbsolutePath().toString();
            String resultadoPython = ejecutarPython(rutaAbsolutaXml);

            // 4. Convertir JSON a Objeto y guardar en BD
            ObjectMapper objectMapper = new ObjectMapper();
            GestionAmbiental nuevaCarga = objectMapper.readValue(resultadoPython, GestionAmbiental.class);

            ambientalRepository.save(nuevaCarga);

            System.out.println(">>> Registro guardado en BD: " + nuevaCarga.getEmisor());
            model.addAttribute("mensaje", "¡Éxito! Datos guardados en Gestión Ambiental para: " + nuevaCarga.getEmisor());

        } catch (IOException e) {
            model.addAttribute("mensaje", "Error al procesar archivo: " + e.getMessage());
        } catch (Exception e) {
            model.addAttribute("mensaje", "Error al guardar en base de datos: " + e.getMessage());
        }

        return "accidentes/subir_xml";
    }

    private String ejecutarPython(String rutaXml) {
        try {
            // RUTA DEL INTÉRPRETE (Ajustada a tu instalación)
            String pythonPath = "C:/Users/alex_/AppData/Local/Programs/Python/Python314/python.exe";

            // RUTA DEL SCRIPT EN EL DISCO D (Dirección actualizada según tu solicitud)
            String scriptPath = "D:/Descargas/ehs_hub/ehs_hub/scripts/procesar_xml.py";

            // Normalizar diagonales para evitar errores en Windows
            String rutaLimpiaXml = rutaXml.replace("\\", "/");

            ProcessBuilder pb = new ProcessBuilder(pythonPath, scriptPath, rutaLimpiaXml);
            pb.redirectErrorStream(true);
            Process p = pb.start();

            BufferedReader in = new BufferedReader(new InputStreamReader(p.getInputStream()));
            StringBuilder resultado = new StringBuilder();
            String linea;
            while ((linea = in.readLine()) != null) {
                resultado.append(linea);
            }

            int exitCode = p.waitFor();
            if (exitCode != 0) {
                return "Error en script de Python (Código " + exitCode + "): " + resultado.toString();
            }

            return resultado.toString();

        } catch (Exception e) {
            return "Excepción al ejecutar Python: " + e.getMessage();
        }
    }
}