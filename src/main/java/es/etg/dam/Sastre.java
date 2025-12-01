package es.etg.dam;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public class Sastre implements Runnable {

    private final String MSG_ERROR = "El Saste %s no ha podido crear el traje %d";
    private Taller taller;
    private String nombre;
    private int numeroTrajes;

    @Override
    public void run() {
        for (int i = 1; i <= numeroTrajes; i++) {
            try {
                taller.exponer(nombre, i);
            } catch (InterruptedException e) {
                System.out.println(String.format(MSG_ERROR, nombre, i));
            }
        }
    }
}
