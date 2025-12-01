package es.etg.dam;

import java.util.ArrayList;
import java.util.List;

public class App {
    private static final String SASTRE = "Juan";
    private static final String DISTRIBUIDOR = "Jose";
    private static final int NUMERO_TRAJES = 15;
    public static final String MSG_FINAL = "Ha terminado el programa";

    public static void main(String[] args) throws Exception {
        List<Thread> hilos = new ArrayList<>();
        Taller taller = new Taller();

        Thread hiloSastre = new Thread(new Sastre(taller, SASTRE, NUMERO_TRAJES));
        hilos.add(hiloSastre);
        hiloSastre.start();

        Thread hiloDistribuidor = new Thread(new Distribuidor(taller, DISTRIBUIDOR, NUMERO_TRAJES));
        hilos.add(hiloDistribuidor);
        hiloDistribuidor.start();

        for (Thread hilo : hilos) {
            hilo.join();
        }

        System.out.println(MSG_FINAL);
    }
}