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
public class nododoble {
    private nododoble izq;
    private int numero;
    private nododoble der;

    public nododoble() {
        this.izq = null;
        this.numero = numero;
        this.der = null;
    }

    public nododoble getIzq() {
        return izq;
    }

    public void setIzq(nododoble izq) {
        this.izq = izq;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public nododoble getDer() {
        return der;
    }

    public void setDer(nododoble der) {
        this.der = der;
    }
    
    
}

