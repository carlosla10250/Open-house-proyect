package edu.cecade.asistente.service;

import edu.cecade.asistente.config.Configuracion; // Importa la clase con C mayúscula
import edu.cecade.asistente.model.DatosClima;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class ServicioClima {

    public DatosClima obtenerClima() throws Exception {

        HttpClient client = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(5))
                .build();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(Configuracion.Api_clima)) // Usa la C mayúscula aquí
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() == 200) {
            // Al usar Configuracion (con mayúscula), Java sabe que es la clase y no una carpeta
            return new DatosClima(Configuracion.Ciudad, response.body().trim());
        } else {
            throw new RuntimeException("Código de estado HTTP incorrecto: " + response.statusCode());
        }
    }
}