package com.generadoroficios.backend.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "historial_oficios")
public class HistorialOficio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String oficioReferencia;

    private String tipoFormato;
    private String delegacionNombre;
    private String delegadoNombre;
    private String folioGenerado;

    @Column(name = "fecha_generacion")
    private LocalDateTime fechaGeneracion;

    private String totalAutorizado;

    public HistorialOficio() {
        this.fechaGeneracion = LocalDateTime.now();
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getOficioReferencia() { return oficioReferencia; }
    public void setOficioReferencia(String oficioReferencia) { this.oficioReferencia = oficioReferencia; }
    public String getTipoFormato() { return tipoFormato; }
    public void setTipoFormato(String tipoFormato) { this.tipoFormato = tipoFormato; }
    public String getDelegacionNombre() { return delegacionNombre; }
    public void setDelegacionNombre(String delegacionNombre) { this.delegacionNombre = delegacionNombre; }
    public String getDelegadoNombre() { return delegadoNombre; }
    public void setDelegadoNombre(String delegadoNombre) { this.delegadoNombre = delegadoNombre; }
    public String getFolioGenerado() { return folioGenerado; }
    public void setFolioGenerado(String folioGenerado) { this.folioGenerado = folioGenerado; }
    public LocalDateTime getFechaGeneracion() { return fechaGeneracion; }
    public void setFechaGeneracion(LocalDateTime fechaGeneracion) { this.fechaGeneracion = fechaGeneracion; }
    public String getTotalAutorizado() { return totalAutorizado; }
    public void setTotalAutorizado(String totalAutorizado) { this.totalAutorizado = totalAutorizado; }
}