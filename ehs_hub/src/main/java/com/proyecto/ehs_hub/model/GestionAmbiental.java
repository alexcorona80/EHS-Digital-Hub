package com.proyecto.ehs_hub.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "gestion_ambiental")
public class GestionAmbiental {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String emisor;
    private String fechaXml;
    private Double total;
    private String manifiesto;
    private LocalDateTime fechaCarga;

    public GestionAmbiental() {
        this.fechaCarga = LocalDateTime.now();
    }

    // --- GETTERS Y SETTERS MANUALES (Cópialos tal cual) ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getEmisor() { return emisor; }
    public void setEmisor(String emisor) { this.emisor = emisor; }

    public String getFechaXml() { return fechaXml; }
    public void setFechaXml(String fechaXml) { this.fechaXml = fechaXml; }

    public Double getTotal() { return total; }
    public void setTotal(Double total) { this.total = total; }

    public String getManifiesto() { return manifiesto; }
    public void setManifiesto(String manifiesto) { this.manifiesto = manifiesto; }

    public LocalDateTime getFechaCarga() { return fechaCarga; }
    public void setFechaCarga(LocalDateTime fechaCarga) { this.fechaCarga = fechaCarga; }
}