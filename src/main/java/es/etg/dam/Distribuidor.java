package es.etg.dam;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public class Distribuidor implements Runnable {

    private final String MSG_ERROR = "El Distribuidor %s no ha podido vender el traje %d";
    private Taller taller;
    private String nombre;
    private int numeroTrajes;

    @Override
    public void run() {
        for (int i = 1; i <= numeroTrajes; i++) {
            try {
                taller.distribuir(nombre, i);
            } catch (InterruptedException e) {
                System.out.println(String.format(MSG_ERROR, nombre, i));
            }
        }
    }
}
