package extras;

import java.io.*;

public class Nieto {
    public static void main(String[] args) throws Exception {
        // Flujo de entrada desde el Hijo
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // Flujo de salida hacia el Hijo
        PrintWriter pw = new PrintWriter(System.out, true);

        // Leer número
        int numero = Integer.parseInt(br.readLine());
        System.out.println("Nieto recibe: " + numero);

        // Transformación
        numero += 10;
        System.out.println("Nieto transforma a: " + numero);

        // Devolver al Hijo
        pw.println(numero);

        // Cerrar flujos
        br.close();
        pw.close();
    }
}

