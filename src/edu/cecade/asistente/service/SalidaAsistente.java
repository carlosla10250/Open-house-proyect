package edu.cecade.asistente.service;

public class SalidaAsistente {
    private final SintetizadorVoz sintetizadorVoz;

    public SalidaAsistente(SintetizadorVoz sintetizadorVoz) {
        this.sintetizadorVoz = sintetizadorVoz;
    }

    public void decir(String mensaje) {
        System.out.println(mensaje);
        sintetizadorVoz.reproducir(mensaje);
    }

    public void decir(String mensajeConsola, String mensajeVoz) {
        System.out.println(mensajeConsola);
        sintetizadorVoz.reproducir(mensajeVoz);
    }
}
