/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package p;
import java.util.Scanner;
/**
 *
 * @author MARCOS
 */
public class P {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Scanner entrada = new Scanner (System.in);
       int a,invertir=0,b=10,div;
       int [] v = new int [20];
        System.out.println("s");
        a=Integer.parseInt(entrada.next());
//        invertir=invertir*10+a;
//    
//        System.out.println("invert " +invertir);
//        for (int i = 5; i > -1; i--) {
//            a=a%10;
//            
//            v[i]=a;
//        }
//        for (int i = 0; i < 5; i++) {
//            System.out.print(", "  +v[i]);
//        }
        System.out.println("");
       while(a>0)
       { div=a%10;
       
        invertir=invertir*10+div;
        a=a/10;
    }
     System.out.println("numero invertisdo: " +invertir);
}}
