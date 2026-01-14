/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package listadoble;

/**
 *
 * @author MARCOS
 */
public class mainlistadoble {
    public static void main (String [] args){
    listaDoble lista = new listaDoble();
        System.out.println("primero");
    lista.adiUltimo(212);
    lista.adiUltimo(45); 
   lista.adiPrimero(52); 
   lista.adiUltimo(65);
        lista.adiPrimero(54);
        lista.adikesimo(-5, 9898);
        lista.adikesimo(50, 52122);
    lista.mostrar();
//    lista.elikesimo(4);
//    lista.mayor();

    lista.mostrar();
    lista.mostrarkesimo(8);
    lista.mostrar();
    //int o=lista.cantidadnodos();
      //  System.out.println("cantidad de nodos en la lista actuales son: " +o);
    System.out.println("ultimo");
    }
}
