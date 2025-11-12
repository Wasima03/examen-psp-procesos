package ra2.act1;

public class Triangulo extends Thread{

    private double altura;
    private double base;

    public Triangulo(double altura, double base) {
        this.altura=altura;
        this.base=base;
    }
    @Override
    public void run() {
        System.out.println("El area de "+ Thread.currentThread().getName()+" es: "+(base*altura)/2+" cm");
    }
}
