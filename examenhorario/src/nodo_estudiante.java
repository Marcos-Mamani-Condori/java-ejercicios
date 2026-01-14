

import java.util.Random;
import java.util.Scanner;

public class nodo_estudiante {
    private int codigo;

    private String perdedor;
    private String ganador;
    private String fecha;
    private nodo_estudiante sig;

    // constructor
    public nodo_estudiante() {
        this.codigo = 0;
        
        this.perdedor="";
        this.ganador = "";
        this.fecha = "";
        this.sig = null;
    }
    public static int edaddia(){
        int cx=0;
        int valmax=1,valmin=28;
        cx=(int)Math.floor(Math.random()*(valmax-valmin+1)+valmin);
        return cx;
    }
    public static int edadmes(){
        int cx=0;
        int valmax=1,valmin=12;
        cx=(int)Math.floor(Math.random()*(valmax-valmin+1)+valmin);
        return cx;
    }
    public static int edadaño(){
        int cx=0;
        int valmax=2000,valmin=2022;
        cx=(int)Math.floor(Math.random()*(valmax-valmin+1)+valmin);
        return cx;
    }
    public static int edadgana(){
        int cx=0;
        int valmax=0,valmin=3;
        cx=(int)Math.floor(Math.random()*(valmax-valmin+1)+valmin);
        return cx;
    }
     //generar nombre aleatorio
    public static String gener() {
        int cx=0;
        int valmax=4,valmin=7;
        String characters = "ABCDEFGHIJKLMOPQRSTUVWXYZ";
            String randomString = "";
            cx=(int)Math.floor(Math.random()*(valmax-valmin+1)+valmin);
            int length = cx;
            Random rand = new Random();
            
            char[] text = new char[length];
            
            for (int i = 0; i < length; i++){
                text[i] = characters.charAt(rand.nextInt(characters.length()));
            }
            for (int i = 0; i < text.length; i++) {
                randomString += text[i];
            }
        return randomString;
    }
    //generar nombre aleatorio
    public static String generarextencio() {
        int cx=0;
        int valmax=2,valmin=2;
        String characters = "ABCDEFGHIJKLMOPQRSTUVWXYZ";
            String randomString = "";
            cx=(int)Math.floor(Math.random()*(valmax-valmin+1)+valmin);
            int length = cx;
            Random rand = new Random();
            
            char[] text = new char[length];
            
            for (int i = 0; i < length; i++){
                text[i] = characters.charAt(rand.nextInt(characters.length()));
            }
            for (int i = 0; i < text.length; i++) {
                randomString += text[i];
            }
        return randomString;
    }

    //llenar
    public void llenar() {

        Scanner entrada = new Scanner(System.in);
        System.out.print("CODIGO: ");
        this.setCodigo(entrada.nextInt());

        System.out.println("PERDEDOR");
        this.setPerdedor(entrada.next());
        System.out.print("GANADOR: ");
        this.setGanador(entrada.next());
        System.out.print("FECHA: ");
        this.setFecha(entrada.next());
    }

    public void llenar(int codigo, String perdedor, String ganador,String fecha) {

        this.setCodigo(codigo);
 
        this.setPerdedor(perdedor);
        this.setGanador(ganador);
        this.setFecha(fecha);
    }

    //mostrar
    public void mostrar() {
//        System.out.println("Datos del estudiante");
//        System.out.println("CODIGO: " + this.codigo);
//        System.out.println("NOMBRES: " + this.nombres);
//        System.out.println("APELLIDOS: " + this.apellidos);
//        System.out.println("CI: " + this.ci);
//        System.out.println("EXT: " + this.ext);
//        System.out.println("EDAD: " + this.edad);
//        System.out.println("DIRECCION: " + this.direccion);
    System.out.print("[" + this.getCodigo()+ " "+this.getPerdedor()+ " "+this.getGanador()+" " + this.getFecha()+ "]");
            System.out.print(" -> ");
    }

    // get-set
    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }



    public nodo_estudiante getSig() {
        return sig;
    }

    public void setSig(nodo_estudiante sig) {
        this.sig = sig;
    }

 
    public String getGanador() {
        return ganador;
    }

    public void setGanador(String ganador) {
        this.ganador = ganador;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getPerdedor() {
        return perdedor;
    }

    public void setPerdedor(String perdedor) {
        this.perdedor = perdedor;
    }

}
