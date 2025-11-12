package extras;

import java.io.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

public class Restaurante{

    public static void main(String[] args) throws Exception {
        int mesas = 5;
        int capacidad = 20;
        int grupoId = 1;
        Random rand = new Random();

        while (true) {
            // Crear un grupo aleatorio
            int size = rand.nextInt(1, 6); // 1 a 5 personas
            boolean vip = rand.nextInt(10) < 2; // 20% VIP
            String tipo = vip ? "VIP" : "Normal";

            // Llamamos a un proceso que simula al grupo
            List<String> command = new ArrayList<>();
            command.add("java"); // comando java
            command.add("Grupo"); // clase Grupo (ver abajo)
            command.add(tipo);
            command.add(String.valueOf(size));
            command.add(String.valueOf(grupoId));
            command.add(String.valueOf(mesas));
            command.add(String.valueOf(capacidad));

            ProcessBuilder pb = new ProcessBuilder(command);
            pb.inheritIO(); // para ver la salida por consola
            pb.start();

            grupoId++;
            Thread.sleep(rand.nextInt(500, 1500));
        }
    }
}

