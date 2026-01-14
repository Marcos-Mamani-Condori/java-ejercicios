/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package listas;

/**
 *
 * @author MARCOS
 */

    public class nodo {
    // atributos
    private int dato;
    private nodo sig;
    //constructor
    public nodo(){
        this.dato = 0;
        this.sig = null;
    }
    //get-set
    public int getDato() {
        return dato;
    }
    public void setDato(int dato) {
        this.dato = dato;
    }
    public nodo getSig() {
        return sig;
    }
    public void setSig(nodo sig) {
        this.sig = sig;
    }    
}
    
       
    
