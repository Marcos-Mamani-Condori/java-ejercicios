/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package lista;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author MARCOS
 */
public class lista2 {
    public static void main(String [] args){
        // manejar array list
        List<String> nombres= new ArrayList<String>();
        nombres.add("MARIO");
        nombres.add("VERONICA");
        nombres.add("JULIO");
        nombres.add("GRACIELA");
        //mostrar los elementos 
        System.out.println(nombres);
        //eliminar un dato
        nombres.remove(1);
        
        System.out.println(nombres);
        nombres.add(2, "JULIO CESAR");
        System.out.println(nombres);
    }
}
