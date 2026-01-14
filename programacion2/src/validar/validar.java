/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package validar;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 *
 * @author MARCOS
 */
public class validar {
    public static boolean esNumero  (String numero){
        try {
            Integer.parseInt(numero);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    public static boolean esCadena(String cadena) {
        boolean sw = true;
        int[] vectorC = {65,66,67,68,69,70,71,72,73,74,75,76,77,78,
            79,80,81,82,83,84,85,86,87,88,89,90};
        cadena = cadena.toUpperCase();
        for (int i = 0; i < cadena.length(); i++) {
            char c = cadena.charAt(i);
            sw = false;
            for (int j = 0; j < vectorC.length; j++) {
                if((int)c == vectorC[j]){
                    sw = true;
                }
            } 
            if(sw == false) {
                i = cadena.length();
            }    
        }
        return sw;
    }
    public static boolean EsEmail(String email) {
        // Patron para validar el email
         Pattern patron = Pattern.compile("^[_a-z0-9-\\+]+(\\.[_a-z0-9-]+)*@[a-z0-9-]+(\\.[a-z0-9]+)*(\\.[a-z]{2,})$");
        Matcher m = patron.matcher(email.toLowerCase());
        return m.find();
    }
}
