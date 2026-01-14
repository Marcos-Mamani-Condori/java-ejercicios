/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main;

/**
 *
 * @author MARCOS RODRIGO MAMANI CONDORI
 */
public class tarea {
    
    public static void main (String []args){
        //crear una matriz
        int fil =4;
        int col=3;
        int [][] mat = new int [fil+1][col+1];
        int s=0;
        //llenar una matriz
        for (int i = 1; i <= fil; i++) {
            for (int j = 1; j <= col; j++) {
                mat[i][j]=(int)(Math.random()*20);
            }
        }
        //mostrar matriz
        for (int i = 1; i <= fil; i++) {
            for (int j = 1; j <= col; j++) {
                //sumar toda la matriz
//                s=s+mat[i][j];
                System.out.print(mat[i][j]+ "\t");
            }System.out.println(" ");}
//        for (int j = 3; j <= col; j++) {
//      
//        for (int i = 1; i <= fil; i++) {
//            s=s+mat[i][j];
//        }}
for (int j = 3; j <= col; j++) {
      
        for (int i = 1; i <= fil; i++) {
            s=s+mat[i][j];
        }}
        System.out.println("la suma total de la columna 3 es: " +s);
            }

    }

