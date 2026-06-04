package edu.cecade.asistente.app;

import edu.cecade.asistente.service.*;

import java.util.ArrayList;
import java.util.Scanner;

public class AsistenteVirtual {
    private final Scanner scanner;
    private final Calculadora calculadora;
    private final ServicioClima servicioClima;
    private final GeneradorChistes generadorChistes;
    private final ReproductorMusica reproductorMusica;
    private final SintetizadorVoz sintetizadorVoz;
    private final SalidaAsistente salidaAsistente;

    public AsistenteVirtual() {
        this.scanner = new Scanner(System.in);
        this.calculadora = new Calculadora();
        this.servicioClima = new ServicioClima();
        this.generadorChistes = new GeneradorChistes();
        this.sintetizadorVoz = new SintetizadorVoz();
        this.salidaAsistente = new SalidaAsistente(sintetizadorVoz);
        this.reproductorMusica = new ReproductorMusica(salidaAsistente);
    }

    public void iniciarFlujoPrincipal() {

        decir("Asistente: Hola, soy tu asistente virtual.");
        decir("Asistente: ¿En qué puedo ayudarte?");

        boolean salir = false;


        while (!salir) {
            mostrarMenu();
            System.out.print("\nElige una opción (Escribe el número o palabra clave): ");
            String entradaUsuario = scanner.nextLine().toLowerCase().trim();

            switch (entradaUsuario) {
                case "1", "operacion", "aritmética" -> ejecutarModuloCalculadora();
                case "2", "clima" -> ejecutarModuloClima();
                case "3", "chiste" -> decir("\nAsistente: " + generadorChistes.obtenerChisteAleatorio());
                case "4", "música", "musica" -> ejecutarModuloMusica();
                case "5", "salir" -> {
                    decir("\nAsistente: Gracias por usar el asistente virtual. Hasta luego."); // RF-09
                    salir = true;
                }
                default -> decir("Asistente: Opción inválida. Intenta de nuevo.");
            }
        }
    }

    private void mostrarMenu() {
        System.out.println("\n-------------------------------------------");
        System.out.println("1. Realizar una operación aritmética");
        System.out.println("2. Mostrar clima de Escuintla");
        System.out.println("3. Contar un chiste");
        System.out.println("4. Reproducir música");
        System.out.println("5. Salir");
        System.out.println("-------------------------------------------");
    }

    private void ejecutarModuloCalculadora() {
        System.out.print("Elige la operación (suma, resta, multiplicacion, division): ");
        String operacion = scanner.nextLine().toLowerCase().trim();

        if (!operacion.equals("suma") && !operacion.equals("resta") &&
                !operacion.equals("multiplicacion") && !operacion.equals("division")) {
            decir("Asistente: Operación aritmética no reconocida.");
            return;
        }

        ArrayList<Double> listaNumeros = new ArrayList<>();
        boolean agregando = true;

        while (agregando) {
            System.out.print("Ingresa un número: ");
            String token = scanner.nextLine();
            try {
                double num = Double.parseDouble(token);
                listaNumeros.add(num);
            } catch (NumberFormatException e) {

                decir("Asistente: Eso no es un número válido. Intenta de nuevo.");
                continue;
            }

            System.out.print("¿Deseas ingresar otro número? (sí/no): ");
            String respuesta = scanner.nextLine().toLowerCase().trim();
            if (respuesta.equals("no") || respuesta.equals("n")) {
                agregando = false;
            }
        }

        try {
            double resultado = calculadora.calcular(operacion, listaNumeros);
            decir("Asistente: Resultado: " + resultado);
        } catch (IllegalArgumentException | ArithmeticException ex) {
            decir("Asistente: " + ex.getMessage());
        }
    }

    private void ejecutarModuloClima() {
        try {
            System.out.println();
            String reporteCompleto = servicioClima.obtenerClima();
            String resumenVoz;
            try {
                resumenVoz = servicioClima.obtenerResumenClimaParaVoz();
            } catch (Exception e) {
                resumenVoz = "El reporte climático está disponible en pantalla, pero no pude preparar el resumen de voz.";
            }
            decir("Asistente: " + reporteCompleto, "Asistente: " + resumenVoz);
        } catch (Exception e) {

            decir("Asistente: No se pudo consultar el clima en este momento. Verifica tu conexión o intenta más tarde.");
        }
    }

    private void ejecutarModuloMusica() {
        System.out.print(" ¿Qué canción quieres escuchar? ");
        String cancionSolicitada = scanner.nextLine();
        if (cancionSolicitada.isBlank()) {
            decir("Asistente: No especificaste ninguna canción.");
            return;
        }
        reproductorMusica.buscarYReproducir(cancionSolicitada);
    }

    private void decir(String mensaje) {
        salidaAsistente.decir(mensaje);
    }

    private void decir(String mensajeConsola, String mensajeVoz) {
        salidaAsistente.decir(mensajeConsola, mensajeVoz);
    }
}
