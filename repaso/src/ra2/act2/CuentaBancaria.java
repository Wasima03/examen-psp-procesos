package ra2.act2;

public class CuentaBancaria {
    private final int saldoInicial = 1000;
    private int saldoActual;

    public CuentaBancaria(){
        this.saldoActual=saldoInicial;
    }
    public void retirarDinero(int cantidad,String nombre){
        if(cantidad>saldoActual){
            System.out.println("Saldo insuficiente/ "+nombre+" ha retirado "+saldoActual+" de "+cantidad);
            this.saldoActual=0;
        }
        else{
            this.saldoActual-=cantidad;
        }
    }
    public void depositarDinero(int cantidad,String nombre){
        System.out.println(nombre+" ha depositado "+cantidad);
        this.saldoActual+=cantidad;
    }
    public int getSaldoInicial(){
        return this.saldoInicial;
    }
    public int getSaldoActual(){
        return this.saldoActual;
    }
}
