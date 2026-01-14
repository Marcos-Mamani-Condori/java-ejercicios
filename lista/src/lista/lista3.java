/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package lista;

import java.util.LinkedList;
import java.util.List;

/**
 *
 * @author MARCOS
 */
public class lista3 {
    public static void main(String[]args){
        List<String> nombres = new LinkedList<String>();
        nombres.add("MARIO");
        nombres.add("VANESA");
        nombres.add("JULIO");
        nombres.add("PEDRO");
        //mostrar el contenido
        System.out.println(nombres);
        nombres.remove(2);
        System.out.println(nombres);
        nombres.clear();
        System.out.println(nombres);
    }
}
