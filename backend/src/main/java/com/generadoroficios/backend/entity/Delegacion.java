package com.generadoroficios.backend.entity;

import jakarta.persistence.*;

@Entity // Le dice a Spring que esto es una tabla en la base de datos
@Table(name = "delegaciones") // Nombre de la tabla en PostgreSQL
public class Delegacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // El ID se auto-incrementa (SERIAL en PostgreSQL)
    private Long id;

    private String nombreDelegacion;
    private String municipio;
    private String nombreDelegado;
    private String cargoDelegado;
    private String tituloDelegado;

    // Constructores, Getters y Setters (Spring los necesita para funcionar)
    public Delegacion() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombreDelegacion() { return nombreDelegacion; }
    public void setNombreDelegacion(String nombreDelegacion) { this.nombreDelegacion = nombreDelegacion; }
    public String getMunicipio() { return municipio; }
    public void setMunicipio(String municipio) { this.municipio = municipio; }
    public String getNombreDelegado() { return nombreDelegado; }
    public void setNombreDelegado(String nombreDelegado) { this.nombreDelegado = nombreDelegado; }
    public String getCargoDelegado() { return cargoDelegado; }
    public void setCargoDelegado(String cargoDelegado) { this.cargoDelegado = cargoDelegado; }
    public String getTituloDelegado() { return tituloDelegado; }
    public void setTituloDelegado(String tituloDelegado) { this.tituloDelegado = tituloDelegado; }
}