package com.generadoroficios.backend.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "delegaciones")
public class Delegacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombreDelegacion;
    private String municipio;
    private String nombreDelegado;
    private String cargoDelegado;
    private String tituloDelegado;

    // Nuevos campos para el C.C.P. dinámico
    private String nombreSubcoordinador;
    private String cargoSubcoordinador;
    private String nombreJefeJuridico;
    private String cargoJefeJuridico;

    private String oficioDele;

    public Delegacion() {}

    // --- Getters y Setters ---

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

    public String getNombreSubcoordinador() { return nombreSubcoordinador; }
    public void setNombreSubcoordinador(String nombreSubcoordinador) { this.nombreSubcoordinador = nombreSubcoordinador; }

    public String getCargoSubcoordinador() { return cargoSubcoordinador; }
    public void setCargoSubcoordinador(String cargoSubcoordinador) { this.cargoSubcoordinador = cargoSubcoordinador; }

    public String getNombreJefeJuridico() { return nombreJefeJuridico; }
    public void setNombreJefeJuridico(String nombreJefeJuridico) { this.nombreJefeJuridico = nombreJefeJuridico; }

    public String getCargoJefeJuridico() { return cargoJefeJuridico; }
    public void setCargoJefeJuridico(String cargoJefeJuridico) { this.cargoJefeJuridico = cargoJefeJuridico; }

    public String getOficioDele() { return oficioDele; }
    public void setOficioDele(String oficioDele) { this.oficioDele = oficioDele; }
}