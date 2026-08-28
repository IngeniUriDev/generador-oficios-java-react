package com.generadoroficios.backend.dto;

public class OficioRequestDTO {
    private Long delegacionId; // Para saber de qué delegación sacar los nombres fijos
    private String tipoFormato;
    private String fecha;
    private String folio;
    private String oficioReferencia;

    // Datos de la tabla
    private String numInscripciones;
    private String importeInscripciones;
    private String numCertificados;
    private String importeCertificados;
    private String totalAutorizado;

    // Getters y Setters (Genera todos automáticamente o cópialos)
    public Long getDelegacionId() { return delegacionId; }
    public void setDelegacionId(Long delegacionId) { this.delegacionId = delegacionId; }
    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }
    public String getFolio() { return folio; }
    public void setFolio(String folio) { this.folio = folio; }
    public String getOficioReferencia() { return oficioReferencia; }
    public void setOficioReferencia(String oficioReferencia) { this.oficioReferencia = oficioReferencia; }
    public String getNumInscripciones() { return numInscripciones; }
    public void setNumInscripciones(String numInscripciones) { this.numInscripciones = numInscripciones; }
    public String getImporteInscripciones() { return importeInscripciones; }
    public void setImporteInscripciones(String importeInscripciones) { this.importeInscripciones = importeInscripciones; }
    public String getNumCertificados() { return numCertificados; }
    public void setNumCertificados(String numCertificados) { this.numCertificados = numCertificados; }
    public String getImporteCertificados() { return importeCertificados; }
    public void setImporteCertificados(String importeCertificados) { this.importeCertificados = importeCertificados; }
    public String getTotalAutorizado() { return totalAutorizado; }
    public void setTotalAutorizado(String totalAutorizado) { this.totalAutorizado = totalAutorizado; }
    public String getTipoFormato() { return tipoFormato; }
    public void setTipoFormato(String tipoFormato) { this.tipoFormato = tipoFormato; }
}