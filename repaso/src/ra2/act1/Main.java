package ra2.act1;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main() {
        Scanner sc = new Scanner(System.in);
        int num;
        int numPrioridad = 0;
        boolean prioridad=false;
        double altura;
        double base;
        List<Triangulo> hilos = new ArrayList<>();
        int contador=1;
        System.out.println("Introduce la cantidad de triángulos: ");
        try{
            num=sc.nextInt();
            sc.nextLine();
            while(true){
                System.out.print("Quieres asignar prioridad(S/N): ");
                String opc=sc.nextLine();
                if(opc.equalsIgnoreCase("S")){
                    prioridad=true;
                    break;
                }
                else if(opc.equalsIgnoreCase("N")){
                    prioridad=false;
                    break;
                }
                else{
                    System.out.println("Respuesta no válida.");
                }
            }
            for (int i=0;i<num;i++){
                System.out.println("Triángulo "+(i+1)+" : ");
                System.out.print("Introduce la altura: ");
                altura=sc.nextDouble();
                System.out.print("Introduce la base: ");
                base=sc.nextDouble();
                if (prioridad){
                    System.out.print("Introduce la prioridad del 1 al 10: ");
                    numPrioridad=sc.nextInt();
                }
                Triangulo t = new Triangulo(altura,base);
                if (prioridad){
                    t.setPriority(numPrioridad);
                }
                hilos.add(t);
            }
        }catch (InputMismatchException a){
            System.out.println("Cantidad no identificada");
        }

        for (Triangulo t : hilos){
            t.setName("Triangulo"+contador);
            t.start();
            contador++;
        }
        for (Triangulo t:hilos){
            try {
                t.join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
