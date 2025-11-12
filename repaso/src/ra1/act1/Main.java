package ra1.act1;
import java.io.*;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static ProcessBuilder pb=new ProcessBuilder();
    static Process process;
    static String linea;
    static BufferedReader br;
    static void main(String[] args) {
        int opcion;
        try {
            do{
                System.out.println("----MENÚ DE OPCIONES----");
                System.out.println("1.Ejecutar ping.");
                System.out.println("2.Listar archivos.");
                System.out.println("3.Leer procesos.");
                System.out.println("4.Ejecutar navegador.");
                System.out.println("5.Salir.");
                System.out.println("------------------------");
                System.out.println("Selecciona una opción.");

                opcion=sc.nextInt();
                sc.nextLine();
                switch (opcion){
                    case 1: ejecutarPing(); break;
                    case 2: listarArchivos(); break;
                    case 3: leerProcesos(); break;
                    case 4: ejecutarNavegador(); break;
                    case 5: break;
                    default:
                        System.out.println("Opcion no válida");
                        break;
                }
            }while(opcion!=5);
        }catch (InputMismatchException e){
            System.out.println("Opcion no identificada.");
        }
        sc.close();
        try {
            br.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public static void ejecutarPing(){
        try {
            System.out.println("Introduce un destino: ");
            String destino = sc.nextLine();
            if (System.getProperty("os.name").toLowerCase().contains("win")){
                pb.command("cmd","/c", "ping ",destino);
            }
            else{
                pb.command("bash","-c","ping "+destino);
            }
            process = pb.start();
            br=new BufferedReader(new InputStreamReader(process.getInputStream()));
            while((linea=br.readLine())!=null){
                System.out.println(linea);
            }
        }catch (IOException e){
            System.out.println("Error en ejecuciñon de procesos");
        }
        catch (InputMismatchException e){
            System.out.println("Error en entrada/salida de datos");
        }
    }
    public static void listarArchivos(){
        String directorio="";
        try {
            System.out.println("Introduce el directorio a listar: ");
            directorio = sc.nextLine();
            System.out.println("Introduce un  nombre para el archivo: ");
            String nombre = sc.nextLine();

        if (System.getProperty("os.name").toLowerCase().contains("win")){
            pb.command("cmd","/c","dir",directorio);
        }
        else{
            pb.command("bash","-c","ls "+directorio);
        }

        process= pb.start();
        br=new BufferedReader(new InputStreamReader(process.getInputStream()));
        PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(nombre)));

        while((linea=br.readLine())!=null){
            System.out.println(linea);
            pw.write(linea);
        }
        pw.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        catch (InputMismatchException e){
            System.out.println("Directorio no válido ");

        }
    }
    public static void leerProcesos(){
        if (System.getProperty("os.name").toLowerCase().contains("win")){
            pb.command("cmd","/c","tasklist");
        }
        else{
            pb.command("bash","-c","ps aux");
        }
        try {
            process = pb.start();
            br=new BufferedReader(new InputStreamReader(process.getInputStream()));
            while((linea=br.readLine())!=null){
                System.out.println(linea);
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        try {
            System.out.println("Introduce el PID del proceso a eliminar: ");
            String pid = sc.nextLine();
            if (System.getProperty("os.name").toLowerCase().contains("win")){
                pb.command("cmd","/c","tasklist/PID "+pid+" /F");
            }
            else{
                pb.command("bash","-c","kill -9 "+pid);
            }
            process = pb.start();
            br=new BufferedReader(new InputStreamReader(process.getInputStream()));
            while((linea=br.readLine())!=null){
                System.out.println(linea);
            }
        }catch (InputMismatchException e){
            e.printStackTrace();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public static void ejecutarNavegador(){
        System.out.println("Introduce una URL: ");
        try{
        String url = sc.nextLine();
        if (System.getProperty("os.name").toLowerCase().contains("win")){
            pb.command("cmd","/c","start",url);
        }
        else{
            pb.command("bash","-c","xdg-open "+url);
        }
        process = pb.start();
        br=new BufferedReader(new InputStreamReader(process.getInputStream()));

        while((linea=br.readLine())!=null){
        System.out.println(linea);
        }
    }catch (InputMismatchException e){
        e.printStackTrace();}
    catch (IOException e) {
        throw new RuntimeException(e);
    }
    }
}
