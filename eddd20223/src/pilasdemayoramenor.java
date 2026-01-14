
import java.util.Scanner;
import java.util.Stack;
import java.util.Arrays;
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author MARCOS
 */
public class pilasdemayoramenor {
    public static void main(String[] args) {
        Scanner entrada = new Scanner (System.in);
        int cantidad,c=0,mayor=9999999;
        String numero;
          Stack<Integer> pila = new Stack<Integer>();
          Stack<Integer> pila2 = new Stack<Integer>();
          System.out.println("que cantidad de datos desea ingresar a la pila? ");
          cantidad=entrada.nextInt();
                  int vector []=new int [cantidad];
          for (int i = 1; i <= cantidad; i++) {
              System.out.println("ingrese el " +i+ " numero a la pila");
              numero=entrada.next();
              do {                  
                  if(!esNumero(numero+"")){
                      System.out.println("error por favor el dato ingresado no es una numero. Ingrese de nuevo:");
                      numero=entrada.next();
                      c=1;
                  }else{
                      System.out.println("si es numero");
                      c=0;
                  }
                  
              } while (c==1);
                                 pila.add(Integer.parseInt(numero));
   
        }
          for (int i = 0; i < cantidad; i++) {
              vector[i]=pila.pop();

          } Arrays.sort(vector);
          for (int i = 0; i < cantidad; i++) {
              pila2.add(vector[i]);
        }
          for (int i = 0; i < cantidad; i++) {
            pila.add(pila2.pop());
        }
          System.out.println("---------------------------------");
          System.out.print(" " +pila);
    }
        public static boolean esNumero  (String numero){
        try {
            Integer.parseInt(numero);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
