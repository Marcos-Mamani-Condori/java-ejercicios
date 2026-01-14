package binarios_octales;
import java.util.Scanner;
/**
 *
 * @author MARCOS
 */
public class Binarios_octales {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int []v = new int [20];
        int []v2 = new int [20];
        int []v3 = new int [20];
        int []v4 = new int [20];
        int []v5 = new int [20];
        int a = 4,b=0,c=0,n,g=0,h=0;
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
        for (int i = 0; i < 2; i++) {
            if (!(n==3 || n==6 || n==9 || n==12 || n==15 || n==18 || n==21))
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
            System.out.print(" " +v[i]);
        }
                System.out.print(" en octal:");
        //creando un vector nuevo con valores 0 para unirlo al vector original si es necesario
        for (int i = n-1; i >=0; i--) {
            v5[i+h]=v[i];
        }
        //uniendo los dos vectores
        System.out.println("");
        System.out.println("");
        System.out.print("\t\t\t");
        for (int i = 0; i < n ; i++) {
            v[i]=v5[i];
            System.out.print(" " +v[i]);
        }
         g=0;
        //para la creacion del n 4,2,1 
        for (int i = 0; i < n; i++) {
            v2[i]=v[i];
            g++;
            if (!(g ==3))
            {v2[i]=a;
            a=a/2;
            if(!(a==1 || a==2 || a==4))
            {a=4;}
                g=0;}
        }g=n;
        System.out.println("");
        System.out.print("\t\t\t");
        //multiplicando los vectores de v[i] * v2[i]
        for (int i = 0; i < n; i++) {
            
            b=v2[i]*v[i];
            v3[i]=b;
            System.out.print(" " +v2[i]);
        }g=0;
        //sumando de 3 en 3 el v3[] para asi sacar el resultado en octal
        for (int j = 0; j < n/3; j++) {
            if(!(g==n))
            for (int i = g; i < g+3; i++) {
            c=c+v3[i];           
        }   v4[j]=c;
            g=g+3;
            c=0;}
        System.out.println("");
        System.out.print("\t\t\t");
        //agregando la linea del sumando
        for (int i = 0; i < n/3; i++) {
            System.out.print("------");
        }System.out.println("");
        System.out.print("\t\t\t");
        //mostrando el resultado de la suma
        for (int i = 0; i < n; i++) {
            System.out.print(" " +v3[i]);
        }System.out.print ("\t =======> \t");
        for (int i = 0; i < n/3; i++) {
            System.out.print("" +v4[i]);
        }
        //mostrando el resultado final
        System.out.println("");
        System.out.println("");
        System.out.print("en decimal: ");
       for (int i = 0; i < g; i++) {
            System.out.print("" +v[i]);
        }
        System.out.print("\t en octal: 0-");
           for (int i = 0; i < n/3; i++) {
            System.out.print("" +v4[i]);
        }
        System.out.println("");
        System.out.println("");
        System.out.println("\t\t\t\tTABLA");
        System.out.println("\t\t\tBINARIOS     OCTAL");
        System.out.println("\t\t\t  000     =    \t 0");
        System.out.println("\t\t\t  001     =    \t 1");
        System.out.println("\t\t\t  010     =    \t 2");
        System.out.println("\t\t\t  011     =    \t 3");
        System.out.println("\t\t\t  100     =    \t 4");
        System.out.println("\t\t\t  101     =    \t 5");
        System.out.println("\t\t\t  110     =    \t 6");
        System.out.println("\t\t\t  111     =    \t 7");
    }
    
}
