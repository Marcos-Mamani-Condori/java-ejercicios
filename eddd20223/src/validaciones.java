
import java.util.Scanner;
import java.util.Stack;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author MARCOS
 */
public class validaciones {
    public static void main(String[] args) {
        Scanner entrada = new Scanner (System.in);
        String cadena;
        System.out.println("escriba una contraseña de 7 digitos");
        cadena= entrada.next();
         int cod=0;
        do {            
            if (cadena.length()<7){
            System.out.println("error usted escribio menos de 7 digitos ingrese de nuevo");
            cadena =entrada.next();
            cod =1;
        }
            if (cadena.length()>7){
                System.out.println("error usted escribio mas de 7 digitos ingrese de nuevo");
            cadena =entrada.next();
            cod =1;
            }
            if (cadena.length()==7){
                        System.out.println("CORRECTO");
                        cod=0;
            }
            
        } while (cod==1);
         Stack<String> nn = new Stack<String>();
        
        int tamañom = 0, tamaño = cadena.length();
        for (int i = tamaño; i > 0; i--) {
            char c = cadena.charAt(i - 1);
            nn.push(c + "");
        }
        System.out.print("\t");
        System.out.println(nn);
        Stack<String> auxiliar = new Stack<String>();
        Stack<String> auxiliar2 = new Stack<String>();
        System.out.print("\t");
        tamañom=nn.size();
        for (int i = 1; i < tamañom + 1; i++) {
            String caracter = nn.pop();

            char ca = caracter.charAt(0);

            int c = ca;
            auxiliar.push(c+"");
            
        }Stack<String> auxiliar3 = new Stack<String>();
        Stack<String> auxiliar4 = new Stack<String>();
        for (int i = 0; i < tamaño; i++) {
            String numero= auxiliar.pop();
            auxiliar2.add(numero);
            auxiliar3.add(numero);
        }
        
        System.out.println("");
        System.out.println("\t"+auxiliar2);
        
            
       for (int i = 1; i < tamañom + 1; i++) {
        String numero=auxiliar2.pop();
        String binary = Integer.toBinaryString(Integer.parseInt(numero));
        auxiliar4.add(auxiliar2.pop());
        System.out.println(auxiliar2.pop() +" "+binary);
    } 
    }
}
