package edu.cecade.asistente.service;

import edu.cecade.asistente.config.Configuracion;

import java.nio.charset.StandardCharsets;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ServicioClima {

    public String obtenerClima() throws Exception {
        return consultarUrl(Configuracion.Api_clima);
    }

    public String obtenerResumenClimaParaVoz() throws Exception {
        String respuestaJson = consultarUrl(Configuracion.Api_clima_json);
        String temperatura = extraerValor(respuestaJson, "temp_C");
        String sensacionTermica = extraerValor(respuestaJson, "FeelsLikeC");
        String probabilidadLluvia = extraerProbabilidadLluvia(respuestaJson);

        return "La temperatura actual en Escuintla es de " + temperatura + " grados Celsius. "
                + "La sensación térmica es de " + sensacionTermica + " grados Celsius. "
                + "La probabilidad de lluvia es de " + probabilidadLluvia + " por ciento.";
    }

    private String consultarUrl(String url) throws Exception {
        ProcessBuilder procesoCurl = new ProcessBuilder(
                "curl.exe",
                "-s",
                "--max-time",
                "10",
                url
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

        return new String(respuestaCruda, StandardCharsets.UTF_8).strip();
    }

    private String extraerValor(String json, String campo) {
        Pattern patron = Pattern.compile("\"" + Pattern.quote(campo) + "\"\\s*:\\s*\"([^\"]*)\"");
        Matcher matcher = patron.matcher(json);
        if (matcher.find()) {
            return matcher.group(1);
        }

        throw new IllegalArgumentException("No se pudo leer el campo del clima: " + campo);
    }

    private String extraerProbabilidadLluvia(String json) {
        int horaActual = LocalTime.now(ZoneId.of("America/Guatemala")).getHour();
        int bloqueHorario = Math.min(2100, (horaActual / 3) * 300);

        Pattern patronBloqueActual = Pattern.compile(
                "\"time\"\\s*:\\s*\"" + bloqueHorario + "\"[\\s\\S]*?\"chanceofrain\"\\s*:\\s*\"(\\d+)\""
        );
        Matcher matcherBloqueActual = patronBloqueActual.matcher(json);
        if (matcherBloqueActual.find()) {
            return matcherBloqueActual.group(1);
        }

        return extraerValor(json, "chanceofrain");
    }
}
