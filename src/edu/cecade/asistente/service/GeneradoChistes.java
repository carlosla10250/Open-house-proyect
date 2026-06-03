package edu.cecade.asistente.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class GeneradoChistes {
    private final ArrayList<String> chistes;
    private final Random random;
    private int ultimoIndice = -1;

    public GeneradoChistes() {
        this.chistes = new ArrayList<>();
        this.random = new Random();
        inicializarChistes();
    }

    private void inicializarChistes() {
        chistes.add("¿Por qué los programadores confunden Halloween y Navidad? Porque OCT 31 es igual a DEC 25. 🎃🎄");
        chistes.add("¿Qué le dice un bit al otro? Nos vemos en el bus. 🚌");
        chistes.add("Hay 10 tipos de personas: las que entienden binario y las que no. 🤖");
        chistes.add("¿Qué es un programador? Un organismo que convierte cafeína en código fuente. ☕");
        chistes.add("¿Cuántos programadores se necesitan para cambiar una bombilla? Ninguno, es un problema de hardware. 💡");
        chistes.add("Un programador va al supermercado: 'Compra una barra de pan y, si hay huevos, trae una docena'. Volvió con 12 barras de pan. 🥚🥖");
        chistes.add("¿Cuál es el café favorito de los desarrolladores? El Java... pero les amarga la vida. ☕");
        chistes.add("El código limpio es como un buen chiste: si tienes que explicarlo, es malo. 🤡");
    }

    public String obtenerChisteAleatorio() {
        if (chistes.isEmpty()) return "No hay chistes disponibles.";

        int indice;
        // Mejora opcional: Evitar que se repita el mismo chiste de forma consecutiva
        do {
            indice = random.nextInt(chistes.size());
        } while (indice == ultimoIndice && chistes.size() > 1);

        ultimoIndice = indice;
        return chistes.get(indice);
    }
}