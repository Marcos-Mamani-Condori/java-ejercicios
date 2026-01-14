/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package matrices;

import java.util.Scanner;

/**
 *
 * @author MARCOS
 */
public class comprobar_si_una_matriz_es_magica {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int v=0,cont2 = 1, cont = 1, fil, col, sumacol = 0, sumafil = 0, sumadiagonalizq = 0, sumadiagonalder = 0;
        System.out.println("introduzca el numero de filas de la matriz");
        fil = entrada.nextInt();
        System.out.println("introduzca el numero de columnas de la matriz");
        col = entrada.nextInt();
        do {            
            if(fil==col){
                v=0;
            }else{
                System.out.println("error, por favor introduzca matriz con el mismo numero de filas y columnas: ");
                System.out.println("introduzca el numero de filas de la matriz");
        fil = entrada.nextInt();
        System.out.println("introduzca el numero de columnas de la matriz");
        col = entrada.nextInt();
        v=1;
            }
        } while (v==1);
        int[][] matriz = new int[fil + 1][col + 1];
        for (int i = 1; i <= fil; i++) {
            for (int j = 1; j <= col; j++) {
                matriz[i][j] = j;
            }
        }
        //suma de filas y mostrar la matriz creada
        for (int i = 1; i <= fil; i++) {
            System.out.println("");
            sumacol = 0;

            for (int j = 1; j <= col; j++) {
                sumacol = sumacol + matriz[i][j];
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.print(" = " + sumacol);
        }
        System.out.println("");
        System.out.println("----------------------------------------------");
        //suma de columas mas la suma de la diagonal derecha
        for (int i = 1; i <= fil; i++) {
            sumafil = 0;
            for (int j = 1; j <= col; j++) {
                if (cont == cont2) {
                    sumadiagonalder = sumadiagonalder + matriz[cont][cont];
                }
                sumafil = sumafil + matriz[i][i];
                cont++;
            }
            if (cont >= col) {
                cont2++;
                cont = cont2;
            }

            System.out.print(sumafil + "\t");
        }cont=col;cont2=col;
        for (int i = 1; i <= fil; i++) {
            for (int j = col; j >= 1; j--) {
                if (cont == cont2) {
                    sumadiagonalizq = sumadiagonalizq + matriz[cont][cont];
                }
               cont--;
                
            }
            if(!(cont>=1)){
                cont2--;
                cont=cont2;
            }
        }
        System.out.println("");
        System.out.println("la suma de la diagonal derecha es: " + sumadiagonalder);
        System.out.println("la suma de la izquierda es: " +sumadiagonalizq);
    }
}
