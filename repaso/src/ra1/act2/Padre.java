package ra1.act2;

import java.io.*;
import java.util.Scanner;

public class Padre {
    public static void main() {
        Scanner sc = new Scanner(System.in);
        String cadena = "";
        int cont = 0;

        while (true) {
            System.out.print("> ");
            try {
                cadena = sc.nextLine();
                if (cadena.equalsIgnoreCase("fin")){
                    break;
                }
                cont = cadena.length();
                ProcessBuilder pb = new ProcessBuilder("java", "-cp","out/production/repaso","ra1.act2.random");
                Process process = pb.start();
                BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(process.getOutputStream()));
                bw.write(cont+"\n");
                bw.flush();
                bw.close();

                BufferedReader br = new BufferedReader(new InputStreamReader(process.getInputStream()));
                String linea;
                while((linea=br.readLine())!=null){
                    System.out.println(linea);
                }
                br.close();

            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
