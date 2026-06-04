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

    public AsistenteVirtual() {
        this.scanner = new Scanner(System.in);
        this.calculadora = new Calculadora();
        this.servicioClima = new ServicioClima();
        this.generadorChistes = new GeneradorChistes();
        this.reproductorMusica = new ReproductorMusica();
    }

    public void iniciarFlujoPrincipal() {

        System.out.println("Hola, soy tu asistente virtual.");
        System.out.println("¿En qué puedo ayudarte?");

        boolean salir = false;


        while (!salir) {
            mostrarMenu();
            System.out.print("\nElige una opción (Escribe el número o palabra clave): ");
            String entradaUsuario = scanner.nextLine().toLowerCase().trim();

            switch (entradaUsuario) {
                case "1", "operacion", "aritmética" -> ejecutarModuloCalculadora();
                case "2", "clima" -> ejecutarModuloClima();
                case "3", "chiste" -> System.out.println("\nAsistente: " + generadorChistes.obtenerChisteAleatorio());
                case "4", "música", "musica" -> ejecutarModuloMusica();
                case "5", "salir" -> {
                    System.out.println("\nGracias por usar el asistente virtual. Hasta luego."); // RF-09
                    salir = true;
                }
                default -> System.out.println("Opción inválida. Intenta de nuevo.");
            }
        }
    }

    private void mostrarMenu() {
        System.out.println("\n-------------------------------------------");
        System.out.println("1. Realizar una operación aritmética");
        System.out.println("2. Preguntar por el clima");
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
            System.out.println("Operación aritmética no reconocida.");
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

                System.out.println("Eso no es un número válido. Intenta de nuevo.");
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
            System.out.println("Resultado: " + resultado);
        } catch (IllegalArgumentException | ArithmeticException ex) {
            System.out.println(ex.getMessage());
        }
    }

    private void ejecutarModuloClima() {
        try {
            System.out.println();
            mostrarReporteClima(servicioClima.obtenerClima());
        } catch (Exception e) {

            System.out.println("No se pudo consultar el clima en este momento. Verifica tu conexión o intenta más tarde.");
        }
    }

    private void mostrarReporteClima(String reporteClima) {
        String linea = "+" + "-".repeat(38) + "+";

        System.out.println(linea);
        System.out.println("|        CLIMA ACTUAL - WTTR.IN        |");
        System.out.println(linea);
        System.out.println(reporteClima);
        System.out.println(linea);
    }

    private void ejecutarModuloMusica() {
        System.out.print("Asistente: ¿Qué canción quieres escuchar? ");
        String cancionSolicitada = scanner.nextLine();
        if (cancionSolicitada.isBlank()) {
            System.out.println("No especificaste ninguna canción.");
            return;
        }
        reproductorMusica.buscarYReproducir(cancionSolicitada);
    }
}
