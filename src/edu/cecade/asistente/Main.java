package edu.cecade.asistente;

import edu.cecade.asistente.app.AsistenteVirtual;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public class Main {
    public static void main(String[] args) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));

        AsistenteVirtual asistente = new AsistenteVirtual();
        asistente.iniciarFlujoPrincipal();
    }
}
