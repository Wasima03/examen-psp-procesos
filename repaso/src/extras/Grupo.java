package extras;

import java.util.concurrent.ThreadLocalRandom;

public class Grupo {
    public static void main(String[] args) {
        try {
            String tipo = args[0];
            int size = Integer.parseInt(args[1]);
            int id = Integer.parseInt(args[2]);
            int mesas = Integer.parseInt(args[3]);
            int capacidad = Integer.parseInt(args[4]);

            System.out.println(tipo + " Grupo-" + id + " llega con " + size + " personas.");

            // Simular espera por mesa y capacidad
            Thread.sleep(ThreadLocalRandom.current().nextInt(500, 1500));

            System.out.println(tipo + " Grupo-" + id + " se sienta a comer.");
            Thread.sleep(ThreadLocalRandom.current().nextInt(1000, 5000));

            System.out.println(tipo + " Grupo-" + id + " termina y se va.");

        } catch (InterruptedException e) {
            System.out.println("Grupo interrumpido y se va de inmediato.");
        }
    }
}
