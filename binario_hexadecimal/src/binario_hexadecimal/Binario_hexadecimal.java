/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package binario_hexadecimal;
import java.util.Scanner;
/**
 *
 * @author MARCOS
 */
public class Binario_hexadecimal {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Scanner entrada = new Scanner(System.in);
        int []v = new int [20];
        int []v2 = new int [20];
        int []v3 = new int [20];
        int []v4 = new int [20];
        int []v5 = new int [20];
        int a = 8,b=0,c=0,n,g=0,h=0;
        String A = "A",B="B",C="C",D="D",E="E",F="F";
        System.out.print("\t introduzca el tamaño del vector: ");
        n=Integer.parseInt(entrada.next());
        System.out.println("");
         //hacemos que el vector de numeros random binarios
        for (int i = 0; i < n; i++) {
            v[i]=(int)(Math.random()*2);
        }
        //para poner manualmente los numeros binarios
//        for (int i = 0; i < n; i++) {
//            System.out.print("digite un numero binario");
//            int m = Integer.parseInt(entrada.next());
//            v[i]=m;
//                    }
g=n;
        System.out.print("\t n: " +n);
        //convirtiendo el numero binario aumentando algunos 0 si su tamaño no es 3,6,9,12
        for (int i = 0; i < 3; i++) {
            if (!(n==4 || n==8 || n==12 || n==16 || n==20 || n==24 || n==28))
            {
                n=n+1;
                h++;
            }
        }
           System.out.print("\t ===========> \t " +n);
           System.out.println("");
           System.out.println("");
           System.out.print("convertir el numero binario:  ");
                for (int i = 0; i < g; i++) {
            System.out.print("" +v[i]);
        }
                System.out.print(" en hexadecimal: ");
        //creando un vector nuevo con valores 0 para unirlo al vector original si es necesario
        for (int i = n-1; i >=0; i--) {
            v5[i+h]=v[i];
        }
        //uniendo los dos vectores
        System.out.println("");
        System.out.println("");
        System.out.print("\t\t");
        for (int i = 0; i < n ; i++) {
            v[i]=v5[i];
            System.out.print(" " +v[i]);
        }
         g=0;
        //para la creacion del n 8,4,2,1 
        for (int i = 0; i < n; i++) {
            v2[i]=v[i];
            g++;
            if (!(g ==4))
            {v2[i]=a;
            a=a/2;
            if(!(a==1 || a==2 || a==4 || a==8))
            {a=8;}
                g=0;}
        }g=n;
        System.out.println("");
        System.out.print("\t\t");
        //multiplicando los vectores de v[i] * v2[i]
        for (int i = 0; i < n; i++) {
            
            b=v2[i]*v[i];
            v3[i]=b;
            System.out.print(" " +v2[i]);
        }g=0;
        //sumando de 3 en 3 el v3[] para asi sacar el resultado en octal
        for (int j = 0; j < n/4; j++) {
            if(!(g==n))
            for (int i = g; i < g+4; i++) {
            c=c+v3[i];           
        }   v4[j]=c;
            g=g+4;
            c=0;}
        System.out.println("");
        System.out.print("\t\t");
        //agregando la linea del sumando
        for (int i = 0; i < n/4; i++) {
            System.out.print("--------");
        }System.out.println("");
        System.out.print("\t\t");
        //mostrando el resultado de la suma
        for (int i = 0; i < n; i++) {
            System.out.print(" " +v3[i]);
        }System.out.print ("\t =======> \t");
        for (int i = 0; i < n/4; i++) {
            System.out.print(" " +v4[i]);
        }
        //mostrando el resultado final
        System.out.println("");
        System.out.println("");
        System.out.print("en decimal: ");
       for (int i = 0; i < g; i++) {
            System.out.print("" +v[i]);
        }
        System.out.print("\t en hexadecimal: 0X-");
           for (int i = 0; i < n/4; i++) {
               g=v4[i];
               
           if (g==10)
           {System.out.print("" +A);}
           else if (g==11)
           {System.out.print("" +B);}
           else if (g==12)
           {System.out.print("" +C);}
           else if (g==13)
           {System.out.print("" +D);}
           else if (g==14)
           {System.out.print("" +E);}
           else if(g==15)
           {System.out.print("" +F);}
           else   
           {System.out.print("" +v4[i]);
           }   g=0;     }
        System.out.println("");
        System.out.println("");
        
        System.out.println("\t\t\t\tTABLA");
        System.out.println("\t\t\tBINARIOS     HEXADECIMAL");
        System.out.println("\t\t\t    0     =    \t 0");
        System.out.println("\t\t\t    1     =    \t 1");
        System.out.println("\t\t\t    2     =    \t 2");
        System.out.println("\t\t\t    3     =    \t 3");
        System.out.println("\t\t\t    4     =    \t 4");
        System.out.println("\t\t\t    5     =    \t 5");
        System.out.println("\t\t\t    6     =    \t 6");
        System.out.println("\t\t\t    7     =    \t 7");
        System.out.println("\t\t\t    8     =    \t 8");
        System.out.println("\t\t\t    9     =    \t 9");
        System.out.println("\t\t\t    10    =      A");
        System.out.println("\t\t\t    11    =      B");
        System.out.println("\t\t\t    12    =      C");
        System.out.println("\t\t\t    13    =      D");
        System.out.println("\t\t\t    14    =      E");
        System.out.println("\t\t\t    15    =      F");
    }
    
}
