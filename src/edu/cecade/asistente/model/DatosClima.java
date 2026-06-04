package edu.cecade.asistente.model;

public class DatosClima {
    private final String ciudad;
    private final String descripcionClima;
    private final double latitud;
    private final int temperaturaCelsius;
    private final int sensacionTermicaCelsius;
    private final int humedadPorcentaje;
    private final int probabilidadLluviaPorcentaje;
    private final String reporteCompleto;

    public DatosClima(String ciudad, String descripcionClima, double latitud, int temperaturaCelsius, int sensacionTermicaCelsius,
                      int humedadPorcentaje, int probabilidadLluviaPorcentaje, String reporteCompleto) {
        this.ciudad = ciudad;
        this.descripcionClima = descripcionClima;
        this.latitud = latitud;
        this.temperaturaCelsius = temperaturaCelsius;
        this.sensacionTermicaCelsius = sensacionTermicaCelsius;
        this.humedadPorcentaje = humedadPorcentaje;
        this.probabilidadLluviaPorcentaje = probabilidadLluviaPorcentaje;
        this.reporteCompleto = reporteCompleto;
    }

    public String getCiudad() {
        return ciudad;
    }

    public String getDescripcionClima() {
        return descripcionClima;
    }

    public double getLatitud() {
        return latitud;
    }

    public int getTemperaturaCelsius() {
        return temperaturaCelsius;
    }

    public int getSensacionTermicaCelsius() {
        return sensacionTermicaCelsius;
    }

    public int getHumedadPorcentaje() {
        return humedadPorcentaje;
    }

    public int getProbabilidadLluviaPorcentaje() {
        return probabilidadLluviaPorcentaje;
    }

    public String getReporteCompleto() {
        return reporteCompleto;
    }
}
