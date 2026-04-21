package com.proyecto.ehs_hub.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "accidentes")
public class Accidente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime fechaHoraAccidente;
    private String nombreEmpleado;
    private String numeroEmpleado;
    private String lugarAccidente; // Este es el que faltaba ahora
    private String areaAnatomica;
    private String tipoLesion;
    private String descripcionAccidente;

    public Accidente() {}

    // --- GETTERS Y SETTERS MANUALES (Indispensables sin Lombok) ---

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDateTime getFechaHoraAccidente() { return fechaHoraAccidente; }
    public void setFechaHoraAccidente(LocalDateTime fechaHoraAccidente) { this.fechaHoraAccidente = fechaHoraAccidente; }

    public String getNombreEmpleado() { return nombreEmpleado; }
    public void setNombreEmpleado(String nombreEmpleado) { this.nombreEmpleado = nombreEmpleado; }

    public String getNumeroEmpleado() { return numeroEmpleado; }
    public void setNumeroEmpleado(String numeroEmpleado) { this.numeroEmpleado = numeroEmpleado; }

    public String getLugarAccidente() { return lugarAccidente; }
    public void setLugarAccidente(String lugarAccidente) { this.lugarAccidente = lugarAccidente; }

    public String getAreaAnatomica() { return areaAnatomica; }
    public void setAreaAnatomica(String areaAnatomica) { this.areaAnatomica = areaAnatomica; }

    public String getTipoLesion() { return tipoLesion; }
    public void setTipoLesion(String tipoLesion) { this.tipoLesion = tipoLesion; }

    public String getDescripcionAccidente() { return descripcionAccidente; }
    public void setDescripcionAccidente(String descripcionAccidente) { this.descripcionAccidente = descripcionAccidente; }
}