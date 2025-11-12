package ra2.act2;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Main{
    public static void main() {
        Scanner sc = new Scanner(System.in);
        int num = 0;
        List<Clientes> hilos = new ArrayList<>();
        CuentaBancaria cb = new CuentaBancaria();

        while(true){
            try{
                System.out.print("Introduce el número de clientes: ");
                num=sc.nextInt();
                sc.nextLine();
                if(num<0){
                    System.out.println("El número de clientes tiene que ser mayor que cero.");
                }
                else{
                    break;
                }
            }catch(InputMismatchException e){
                System.out.println("Datos introducidos no válidos");
            }
        }
        sc.close();

        for (int i=0;i<num;i++){
            Clientes c= new Clientes(5,3000,5,cb);
            c.setName("Cliente"+(i+1));
            hilos.add(c);
            c.start();
        }
        for (Clientes c:hilos){
            try {
                c.join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println("Saldo inicial: "+cb.getSaldoInicial()+"€");
        System.out.println("Saldo actual: "+cb.getSaldoActual());
        System.out.println("Descuadre: "+Math.abs(cb.getSaldoInicial()-cb.getSaldoActual()));

    }
}
