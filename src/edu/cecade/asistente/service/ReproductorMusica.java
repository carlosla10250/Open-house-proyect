package edu.cecade.asistente.service;

import java.awt.Desktop;
import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

public class ReproductorMusica {

    public void buscarYReproducir(String queryBusqueda) {
        try {

            String busquedaCodificada = URLEncoder.encode(queryBusqueda, StandardCharsets.UTF_8);
            String urlFinal = "https://www.youtube.com/results?search_query=" + busquedaCodificada;

            System.out.println("Asistente: Abriendo YouTube con tu búsqueda...");


            if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
                Desktop.getDesktop().browse(URI.create(urlFinal));
            } else {

                System.out.println("No se pudo abrir el navegador automáticamente.");
                System.out.println("Abre este enlace manualmente: " + urlFinal);
            }
        } catch (Exception e) {
            System.out.println("Ocurrió un error inesperado al procesar el enlace de música.");
        }
    }
}
