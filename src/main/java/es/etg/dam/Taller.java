package es.etg.dam;

public class Taller {

    private final int MAX_TRAJES = 1;
    private final int MIN_TRAJES = 0;
    private final String EXPONER = "El Sastre %s ha colocado el traje %d";
    private final String DISTRIBUIR = "El Distribuidor %s ha vendido el traje %d";

    private int numeroTrajes = 0;

    public synchronized void exponer(String nombre, int numTrajes) throws InterruptedException {
        while (numeroTrajes == MAX_TRAJES) {
            wait();
        }
        numeroTrajes++;
        System.out.println(String.format(EXPONER, nombre, numTrajes));
        notify();
    }

    public synchronized void distribuir(String nombre, int numTrajes) throws InterruptedException {
        while (numeroTrajes == MIN_TRAJES) {
            wait();
        }
        numeroTrajes--;
        System.out.println(String.format(DISTRIBUIR, nombre, numTrajes));
        notify();
    }

}
