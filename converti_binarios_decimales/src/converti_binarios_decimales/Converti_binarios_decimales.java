package converti_binarios_decimales;
import java.util.Scanner;
/**
 *
 * @author MARCOS
 */
public class Converti_binarios_decimales {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.out.println("este programa esta diseñado para convertir numeros binarios aleatorios a decimales");
        Scanner entrada = new Scanner (System.in);
        System.out.println("introduzca el tamaño del vector: ");
        int n=Integer.parseInt(entrada.next());
        int [] v = new int [20];
        int [] vd = new int [20];
        int [] vr = new int [20];
        int d=0,a=1,b=2,s=0;
        for (int i = n-1; i >= 0; i--) {
            vd[i] = a;
            a=a*b;
        }
        for (int i = 0; i < n; i++) {
             s=s+vr[i];
        }
        for (int i = 0; i < n; i++) {
            v[i]=(int)(Math.random()*2); 
        }
        for (int i = 0; i < n; i++) {
            vr[i]=v[i]*vd[i];
            s=s+vr[i];
        }
        for (int i = 0; i < n; i++) {
            System.out.print("\t  " +v[i]);
        }
        System.out.println("");
        for (int i = 0; i < n; i++) {
            System.out.print("\t  " +vd[i]);
        }
        System.out.println("");
        System.out.print("    \t ");
        for (int i = 0; i < n; i++) {
            System.out.print("-------");
        }System.out.println("");
        for (int i = 0; i < n; i++) {
            System.out.print("\t  " +vr[i]);
        }
        System.out.println("\t ===============>     suma: " +s);
        System.out.println("");
        System.out.print("el numero binario:   ");
        for (int i = 0; i < n; i++) {
            System.out.print("" +v[i]);
        }
        System.out.print("\t convertido a decimales es: \t");
        System.out.println(""+s);
        System.out.println("");
        System.out.println("fin ");
        
        
    }
}
