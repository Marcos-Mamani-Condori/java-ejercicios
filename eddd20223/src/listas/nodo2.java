/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package listas;

import java.util.Scanner;
import static listas.damenumprimo.esPrimo;

/**
 *
 * @author MARCOS
 */
public class nodo2 {

    private int dato;
    private nodo sig;
    private nodo p;

    public nodo2() {
        this.p = null;
        dato = 0;
        sig = null;
    }

    public void adicionar(int numero) {
        this.setDato(numero);
    }

    //verificar si la lista esta vacia
    public boolean estaVacia() {
        return this.p == null;
    }

    public void adiPrimero(int numero) {
        nodo x = new nodo();
        x.setDato(numero);
//        if(this.estaVacia())
//            this.p = x;
//        else{
//            x.setSig(this.p);
//            this.p = x;
//        }
        if (!this.estaVacia()) {
            x.setSig(this.p);
        }
        this.p = x;
    }

    public void adicionar() {
        Scanner entrada = new Scanner(System.in);
        this.setDato(entrada.nextInt());
    }

    public static boolean esPrimo(int numero) {
        // El 0, 1 y 4 no son primos
        if (numero == 0 || numero == 1 || numero == 4) {
            return false;
        }
        for (int x = 2; x < numero / 2; x++) {
            // Si es divisible por cualquiera de estos números, no
            // es primo
            if (numero % x == 0) {
                return false;
            }
        }
        // Si no se pudo dividir por ninguno de los de arriba, sí es primo
        return true;
    }

    public void mostrarI(){
        if(!this.estaVacia()){
            nodo r; // apuntador auxiliar
            r = this.p;
            while(r != null){
                System.out.print(r.getDato()+" - ");
                r = r.getSig();
            }
        }else
            System.out.println("LISTA VACIA");
    }
public  void generarprimosenlista(){
    int c;
    Scanner entrada=new Scanner (System.in);
    System.out.println("cuantos numeros primos aleatorios desea generar?");
    c=entrada.nextInt();
    for (int i = 0; i < c; i++) {
        int numero;
        numero = (int) (Math.random() * 100);

        while (!(esPrimo(numero))) {
            numero = (int) (Math.random() * 100);
        }
                    this.adiPrimero(numero);

    }
    this.mostrarI();
    System.out.println("");
}
    //main
    public static void main(String[] args) {
        nodo2 nodo = new nodo2();
        nodo.generarprimosenlista();
    }

    public nodo2(int dato, nodo sig) {
        this.dato = dato;
        this.sig = sig;
    }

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
