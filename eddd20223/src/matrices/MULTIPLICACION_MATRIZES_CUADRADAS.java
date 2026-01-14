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
public class MULTIPLICACION_MATRIZES_CUADRADAS {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        //crear una matriz
        int fil;
        int col, numero;
        System.out.println("ingrese el tamaño que quiere que tenga la matriz");
        fil = entrada.nextInt();

        int[][] mat = new int[fil + 1][fil + 1];
        int[][] mat2 = new int[fil + 1][fil + 1];
        int[][] matr = new int[fil + 1][fil + 1];
        int contador2 = 0, s = 0, s2 = 0, contador = 0;
        for (int i = 0; i < fil; i++) {
            for (int j = 0; j < fil; j++) {
                mat[i][j]=(int)(Math.random()*10);
            }
        }
        for (int i = 0; i < fil; i++) {
            for (int j = 0; j < fil; j++) {
                mat2[i][j]=(int)(Math.random()*10);
            }
        }
        for (int i = 0; i < fil; i++) {
            for (int j = 0; j < fil; j++) {
                s=0;
                for (int k = 0; k < fil; k++) {
                    s+=mat[i][k]*mat2[k][j];
                }
                matr[i][j]=s;
            }
        }

        //imprimir resultados4
        System.out.println("PRIMERA MATRIZ");
        for (int i = 0; i < fil; i++) {
            System.out.println("");
            for (int j = 0; j < fil; j++) {
                System.out.print(mat[i][j] + "\t");
            }
        }
        //SEGUNDA MATRIZ
        System.out.println("");
        System.out.println("SEGUNDA MATRIZ ");
        for (int i = 0; i < fil; i++) {
            System.out.println("");
            for (int j = 0; j < fil; j++) {
                System.out.print(mat2[i][j] + "\t");
            }
        }
        //matriz resultante
        System.out.println("");
        System.out.println("MATRIZ RESULTANTE");
        for (int i = 0; i < fil; i++) {
            System.out.println("");
            for (int j = 0; j < fil; j++) {
                System.out.print(matr[i][j] + "\t");
            }
        }
    }
}
