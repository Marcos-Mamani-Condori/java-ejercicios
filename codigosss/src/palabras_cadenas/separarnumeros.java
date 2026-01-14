/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package palabras_cadenas;

/**
 *
 * @author MARCOS
 */
public class separarnumeros {
    public static void main(String[] args) {
        String caracter = "marcos";
        for (int i = 0; i < caracter.length(); i++) {
            char ca= caracter.charAt(i);
            int c = (int) ca;
            System.out.println("El valor ASCII es: " + c);
        }
    

    }
}
