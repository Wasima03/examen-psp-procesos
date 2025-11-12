package extras;

import java.io.*;

public class Hijo {
    public static void main(String[] args) throws Exception {
        // Flujo de entrada desde el Padre
        BufferedReader brPadre = new BufferedReader(new InputStreamReader(System.in));
        // Flujo de salida hacia el Padre
        PrintWriter pwPadre = new PrintWriter(System.out, true);

        // Crear el proceso Nieto
        ProcessBuilder pbNieto = new ProcessBuilder("java", "Nieto");
        Process nieto = pbNieto.start();

        // Flujo de salida al Nieto
        PrintWriter pwNieto = new PrintWriter(nieto.getOutputStream(), true);
        // Flujo de entrada desde el Nieto
        BufferedReader brNieto = new BufferedReader(new InputStreamReader(nieto.getInputStream()));

        // Leer número del Padre
        int numero = Integer.parseInt(brPadre.readLine());
        System.out.println("Hijo recibe del Padre: " + numero);

        // Pasar al Nieto
        pwNieto.println(numero);
        System.out.println("Hijo envía al Nieto: " + numero);

        // Recibir resultado del Nieto
        String resultadoNieto = brNieto.readLine();
        System.out.println("Hijo recibe del Nieto: " + resultadoNieto);

        // Devolver al Padre
        pwPadre.println(resultadoNieto);
        System.out.println("Hijo envía al Padre: " + resultadoNieto);

        // Cerrar flujos
        pwNieto.close();
        brNieto.close();
        pwPadre.close();
        brPadre.close();
    }
}

