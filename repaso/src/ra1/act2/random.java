package ra1.act2;

import java.io.IOException;
import java.util.Scanner;

public class random {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int cifras=sc.nextInt();

        for (int i=0;i<cifras;i++){
            System.out.print((int)(Math.random()*10));
        }
        System.out.println();
        sc.close();

    }
}
