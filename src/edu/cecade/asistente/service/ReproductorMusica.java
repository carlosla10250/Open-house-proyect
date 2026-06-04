package edu.cecade.asistente.service;

import java.awt.Desktop;
import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

public class ReproductorMusica {
    private final SalidaAsistente salidaAsistente;

    public ReproductorMusica(SalidaAsistente salidaAsistente) {
        this.salidaAsistente = salidaAsistente;
    }

    public void buscarYReproducir(String queryBusqueda) {
        try {

            String busquedaCodificada = URLEncoder.encode(queryBusqueda, StandardCharsets.UTF_8);
            String urlFinal = "https://www.youtube.com/results?search_query=" + busquedaCodificada;

            salidaAsistente.decir("Asistente: Abriendo YouTube con tu búsqueda...");


            if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
                Desktop.getDesktop().browse(URI.create(urlFinal));
            } else {

                salidaAsistente.decir("Asistente: No se pudo abrir el navegador automáticamente.");
                salidaAsistente.decir("Asistente: Abre este enlace manualmente: " + urlFinal);
            }
        } catch (Exception e) {
            salidaAsistente.decir("Asistente: Ocurrió un error inesperado al procesar el enlace de música.");
        }
    }
}
