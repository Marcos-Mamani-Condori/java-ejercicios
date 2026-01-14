/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
import java.util.Scanner;

/**
 *
 * @author MARCOS
 */
public class matriz {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        //crear una matriz
        int fil;
        int col;
        System.out.println("ingrese el numero de filas tenga la matriz");
        fil = entrada.nextInt();
        System.out.println("ingrese el numero de columnas tenga la matriz");
        col = entrada.nextInt();
        int[][] mat = new int[fil + 1][col + 1];
        int s = 0;
        //llenar una matriz
        int cont = 1;
        for (int i = 1; i <= fil; i++) {
            for (int j = 1; j <= col; j++) {
//                mat[i][j] = (int)(Math.random()*10);
            }

        }
        int cont2=1, contu = col;
        for (int i = 1; i <= fil; i++) {
                
            for (int j = 1; j <= col; j++) {
                if(cont<=col){
                    mat[cont2][cont]=j;
                           cont++;
                }
                           
            }
          if(cont>=col)  {
              cont2++;
               cont=cont2;
          }
        }

        //mostrar matriz
        System.out.println("------------------------------------");
        for (int i = 1; i <= fil; i++) {
            for (int j = 1; j <= col; j++) {
                //sumar toda la matriz
//                s=s+mat[i][j];
                System.out.print(mat[i][j] + "\t");
            }
            System.out.println(" ");
        }
//        for (int j = 3; j <= col; j++) {
//      
//        for (int i = 1; i <= fil; i++) {
//            s=s+mat[i][j];
//        }}

//        System.out.println("la suma de la comlumna 1 es: ");
//        System.out.println("la suma total de la columna 3 es: " +s);
    }
}
