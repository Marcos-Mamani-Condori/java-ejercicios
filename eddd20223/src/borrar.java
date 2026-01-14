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
public class borrar {

    public static void main(String[] args) {
        //1,3,5,7
        String in, num;
        Scanner entrada = new Scanner(System.in);
        System.out.println("digite la cantidad de impares");
        in = entrada.next();
        for (int i = 0; i < in.length(); i++) {
            char c = in.charAt(i);
            System.out.print(", " + c);
        }
        System.out.println("");
    }
}
