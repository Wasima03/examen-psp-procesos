package ra2.act2;

public class Clientes extends Thread{
    private final int maxOp;
    private final int maxCa;
    private final long maxTi;

    private CuentaBancaria cb = new CuentaBancaria();

    public Clientes(int maxOp, int maxCa, long maxTi, CuentaBancaria cb) {
        this.maxOp = maxOp;
        this.maxCa = maxCa;
        this.maxTi = maxTi;
        this.cb = cb;
    }
    @Override
    public void run(){
        for (int i=0;i<maxOp;i++){
            int cantidad=(int)(Math.random()*maxCa);
            int opcion=(int)(Math.random()*2);
            long espera=(long)(Math.random()*maxTi);
            if(opcion==0){
                cb.depositarDinero(cantidad,getName());
            }
            else{
                cb.retirarDinero(cantidad,getName());
            }
            try {
                sleep(espera);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        }

    }
}
