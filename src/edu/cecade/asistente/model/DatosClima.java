package edu.cecade.asistente.model;

public class DatosClima {
    private final String ciudad;
    private final String reporteCompleto;

    public DatosClima(String ciudad, String reporteCompleto) {
        this.ciudad = ciudad;
        this.reporteCompleto = reporteCompleto;
    }

    public String getCiudad() {
        return ciudad;
    }

    public String getReporteCompleto() {
        return reporteCompleto;
    }
}