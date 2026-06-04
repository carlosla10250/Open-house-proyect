package edu.cecade.asistente.service;

import java.util.Locale;
import java.util.concurrent.TimeUnit;

public class SintetizadorVoz {
    private static final String VARIABLE_TEXTO = "ASISTENTE_TTS_TEXT";
    private static final int TIEMPO_MAXIMO_SEGUNDOS = 25;
    private final boolean disponible;

    public SintetizadorVoz() {
        this.disponible = System.getProperty("os.name", "")
                .toLowerCase(Locale.ROOT)
                .contains("windows");
    }

    public synchronized void reproducir(String texto) {
        String textoParaVoz = prepararTexto(texto);
        if (!disponible || textoParaVoz.isBlank()) {
            return;
        }

        Process proceso = null;
        try {
            proceso = crearProcesoPowerShell(textoParaVoz).start();
            proceso.getOutputStream().close();

            boolean termino = proceso.waitFor(TIEMPO_MAXIMO_SEGUNDOS, TimeUnit.SECONDS);
            if (!termino) {
                proceso.destroyForcibly();
            }
        } catch (Exception e) {
            if (proceso != null && proceso.isAlive()) {
                proceso.destroyForcibly();
            }
        }
    }

    private ProcessBuilder crearProcesoPowerShell(String texto) {
        String script = """
                $texto = $env:ASISTENTE_TTS_TEXT
                if ([string]::IsNullOrWhiteSpace($texto)) { exit }
                Add-Type -AssemblyName System.Speech
                $sintetizador = New-Object System.Speech.Synthesis.SpeechSynthesizer
                $sintetizador.Rate = 0
                $sintetizador.Volume = 100
                $vozSeleccionada = $false
                try {
                    foreach ($cultura in @('es-GT', 'es-MX', 'es-ES', 'es-US')) {
                        try {
                            $sintetizador.SelectVoiceByHints(
                                [System.Speech.Synthesis.VoiceGender]::NotSet,
                                [System.Speech.Synthesis.VoiceAge]::NotSet,
                                0,
                                [System.Globalization.CultureInfo]::GetCultureInfo($cultura)
                            )
                            $vozSeleccionada = $true
                            break
                        } catch {}
                    }
                    if (-not $vozSeleccionada) {
                        $voz = $sintetizador.GetInstalledVoices() |
                            Where-Object { $_.VoiceInfo.Culture.Name -like 'es-*' } |
                            Select-Object -First 1
                        if ($voz -ne $null) {
                            $sintetizador.SelectVoice($voz.VoiceInfo.Name)
                        }
                    }
                } catch {}
                $sintetizador.Speak($texto)
                $sintetizador.Dispose()
                """;

        ProcessBuilder proceso = new ProcessBuilder(
                "powershell.exe",
                "-NoProfile",
                "-NonInteractive",
                "-ExecutionPolicy",
                "Bypass",
                "-Command",
                script
        );
        proceso.redirectErrorStream(true);
        proceso.environment().put(VARIABLE_TEXTO, texto);
        return proceso;
    }

    private String prepararTexto(String texto) {
        if (texto == null) {
            return "";
        }

        return texto
                .replaceAll("(?m)^[-\\s]+$", " ")
                .replaceAll("\\R+", ". ")
                .replaceAll("[\\p{Cntrl}&&[^\r\n\t]]", " ")
                .replace("Asistente:", "")
                .trim();
    }
}
