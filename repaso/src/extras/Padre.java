package extras;

import java.io.*;

public class Padre {
    public static void main(String[] args) throws Exception {
        // Crear el proceso Hijo
        ProcessBuilder pbHijo = new ProcessBuilder("java", "Hijo");
        Process hijo = pbHijo.start();

        // Flujo de salida al Hijo
        PrintWriter pwHijo = new PrintWriter(hijo.getOutputStream(), true);
        // Flujo de entrada desde el Hijo
        BufferedReader brHijo = new BufferedReader(new InputStreamReader(hijo.getInputStream()));

        int numero = 5;
        System.out.println("Padre envía: " + numero);
        pwHijo.println(numero);  // enviar número al Hijo

        // Recibir el resultado del Hijo
        String resultado = brHijo.readLine();
        System.out.println("Padre recibe: " + resultado);

        // Cerrar flujos
        pwHijo.close();
        brHijo.close();
    }
}
