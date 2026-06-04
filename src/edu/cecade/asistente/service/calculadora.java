package edu.cecade.asistente.service;

import java.util.ArrayList;

public class Calculadora {

    public double calcular(String operacion, ArrayList<Double> numeros) {
        // Validación: El programa debe pedir al menos dos números antes de calcular
        if (numeros == null || numeros.size() < 2) {
            throw new IllegalArgumentException("Error: Se necesitan ingresar al menos dos números para operar.");
        }

        double resultado = numeros.get(0);

        // Aplica la operación seleccionada de forma consecutiva a todos los números ingresados
        for (int i = 1; i < numeros.size(); i++) {
            double actual = numeros.get(i);
            switch (operacion) {
                case "suma" -> resultado += actual;
                case "resta" -> resultado -= actual;
                case "multiplicacion" -> resultado *= actual;
                case "division" -> {
                    // Validación de división entre cero para cualquiera de los divisores
                    if (actual == 0) {
                        throw new ArithmeticException("No se puede dividir entre cero.");
                    }
                    resultado /= actual;
                }
                default -> throw new IllegalArgumentException("Operación inválida: " + operacion);
            }
        }
        return resultado;
    }
}