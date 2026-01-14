/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package examen101;

import java.util.StringTokenizer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 *
 * @author MARCOS
 */
public class validacion {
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
    public static boolean primeros7caracteres(String primer){
        boolean sw= true;
        
            String j=primer.substring(0,(primer.length()-2));
            System.out.println("la validaicon de los primeros: " +j);
            if (validacion.esNumero(j)){
                sw =true;
                j="";
            }else{
                sw = false;
            }
        return sw;
    }
    public static boolean ultimos2caracteres(String ultimo){
        boolean sw= true;
            String i=ultimo.substring((ultimo.length()-2),9);
            System.out.println("la cedula de los tulrimos: " +i);
            if (validacion.esNumero(i)){
                sw =false;
                i="";
            }else{
                sw = true;
            }
        return sw;
    }
    public static boolean espaciado(String cadena) {
        boolean sw = true;
        int[] vectorC = {32};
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
        public static boolean delimitarpalabras(String st){
        StringTokenizer pa= new StringTokenizer (st," ");
        String toke;
        int c=0;
        boolean sw =true;
        while (pa.hasMoreTokens()){
            toke=pa.nextToken();
            c++;
            if (c<=2){
                return true;
            }else{
                return false;
            }
        }
        return sw;
    }
}
  

