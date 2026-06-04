package edu.cecade.asistente.service;

import edu.cecade.asistente.config.Configuracion;

import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeUnit;

public class ServicioClima {

    public String obtenerClima() throws Exception {
        ProcessBuilder procesoCurl = new ProcessBuilder(
                "curl",
                "-s",
                "--max-time",
                "10",
                Configuracion.Api_clima
        );
        procesoCurl.redirectErrorStream(true);

        Process proceso = procesoCurl.start();
        byte[] respuestaCruda = proceso.getInputStream().readAllBytes();

        boolean termino = proceso.waitFor(12, TimeUnit.SECONDS);
        if (!termino) {
            proceso.destroyForcibly();
            throw new RuntimeException("La consulta del clima tardó demasiado.");
        }

        if (proceso.exitValue() != 0 || respuestaCruda.length == 0) {
            throw new RuntimeException("curl no pudo obtener el clima.");
        }

        return normalizarSalida(new String(respuestaCruda, StandardCharsets.UTF_8));
    }

    private String normalizarSalida(String respuesta) {
        return respuesta
                .replace("→", "->")
                .replace("←", "<-")
                .replace("↑", "^")
                .replace("↓", "v")
                .strip();
    }
}
