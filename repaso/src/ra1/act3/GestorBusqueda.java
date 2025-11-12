package ra1.act3;

import java.io.IOException;
import java.util.*;

public class GestorBusqueda {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;
        List<Process> lista = new ArrayList<>();
        try {
            while (true) {
                System.out.println("1.Buscar");
                System.out.println("2.Cancelar");
                System.out.println("3.Salir");
                opcion = sc.nextInt();
                switch (opcion) {
                    case 1:
                        System.out.println("Introduce la palabra: ");
                        String palabra = sc.next();
                        System.out.println("Introduce el fichero: ");
                        String fichero = sc.next();
                        if ((palabra.equals("CASA") || palabra.equals("PERRO") || palabra.equals("COCHE")) &&
                                (fichero.equals("1") || fichero.equals("2") || fichero.equals("3") || fichero.equals("4") || fichero.equals("5"))) {
                            ProcessBuilder pb = new ProcessBuilder();
                            pb.command("java", "-cp", "out/production/repaso", "ra1.act3.BuscadorTexto", fichero, palabra);
                            pb.inheritIO();
                            Process process = pb.start();
                            lista.add(process);
                        }
                        else{
                            System.out.println("Datos incorrectos");
                        }
                        break;
                    case 2:
                        while(!lista.isEmpty()){
                            Process p;
                            Iterator<Process> it = lista.iterator();
                            while(it.hasNext()){
                                p=it.next();
                                if(p.isAlive()){
                                   p.destroy();
                                }else{
                                    it.remove();
                                }
                            }
                        }
                        break;
                    case 3:
                        break;
                    default:
                        System.out.println("Opcion no valida");
                }
            }
        } catch (InputMismatchException e) {
            System.out.println("Opcion no identificada");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
