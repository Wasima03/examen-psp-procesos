package ra1.act3;

import javax.swing.*;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class BuscadorTexto extends JFrame {

    public BuscadorTexto() {
        this.setResizable(false);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void buscarTexto(String idFichero, String opcionBucar) {
        String fichero="texto"+idFichero+".txt";
        try {
            BufferedReader br = new BufferedReader(new FileReader(fichero));
            String linea;
            int contador=0;
            while ((linea=br.readLine())!=null){
                if (linea.equals(opcionBucar)){
                    contador++;
                }
            }
            br.close();
            System.out.println("Palabras encontradas: "+contador);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public static void main(String[] args) {
        BuscadorTexto buscadorTexto = new BuscadorTexto();
        buscadorTexto.buscarTexto(args[0],args[1]);

    }

}
