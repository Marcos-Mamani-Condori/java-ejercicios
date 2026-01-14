package palabras_cadenas;


import java.util.StringTokenizer;
import java.util.Scanner;
public class contarpalabras {
    public static void contarpalabras(String st){
        //poner un delimitador(en este caso cuando encuentre un espaciado contara 1 palabra)
    StringTokenizer cont = new StringTokenizer(st," ");
    String toke;
    //c para contar las palabras que tiene la cadena
    int c=0;
    while(cont.hasMoreTokens()){
        toke = cont.nextToken();
        c++;
        System.out.println(c+" "+toke);
    }
        System.out.println("\t la cadena ("+st+ ")\t==== tiene " +c+ " palabras");
    }
    public static void delimitarpalabras(String st){
        StringTokenizer pa= new StringTokenizer (st," ");
        String toke;
        int c=0;
        while (pa.hasMoreTokens()){
            toke=pa.nextToken();
            c++;
            if (c<=2){
                System.out.print("\t"+c+ " "+toke);
            }else{
                System.out.println("error, usted introdujo mas de dos palabras");
            }
        }
    }
    public static void main (String [] args){
        Scanner entrada = new Scanner (System.in);
        String nombre;
        System.out.println("por favor ingrese sus nombres: ");
        nombre= entrada.nextLine();
//        contarpalabras(nombre);
        delimitarpalabras(nombre);
        System.out.println("");
    }
}
