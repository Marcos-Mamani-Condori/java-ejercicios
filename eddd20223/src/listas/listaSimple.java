/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package listas;

import java.util.Scanner;

public class listaSimple {
    
    private nodo p; //atributo de la lista

    public listaSimple() {   
        //constructor    
        this.p = null;
    }

    //verificar si la lista esta vacia
    public boolean estaVacia() {
        return this.p == null;
    }

    //adicionar al principio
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

    //adicionar al final
    public void adiUltimo(int numero) {
        nodo x = new nodo();
        x.setDato(numero);
        if (this.estaVacia()) {
            this.p = x;
        } else {
            nodo r;
            r = this.p;
            while (r.getSig() != null) {
                r = r.getSig();
            }
            r.setSig(x);
        }
    }

    // eliminar al Primer NODO
    public nodo eliPrimero() {
        nodo r = new nodo();
        if (!this.estaVacia()) {
            r = this.p;
            this.p = this.p.getSig();
            r.setSig(null);
        }
        return r;
    }

    //eliminar Ultimo NODO
    public nodo eliUltimo() {
        nodo r = new nodo();
        if (!this.estaVacia()) {
            nodo x;
            r = this.p;
            if (r.getSig() == null) 
                this.p = null;             
            else {
                x = this.p;
                while (r.getSig() != null) {
                    x = r;
                    r = r.getSig();
                }
                x.setSig(null);
            }
        }
        return r;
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
            System.out.println("LITA VACIA");
    }
    
    public void llenar(int cantidad){
        int opcion; Scanner teclado = new Scanner(System.in);
        System.out.println("1. Llenar de ID");
        System.out.println("2. Llenar de DI");
        opcion = teclado.nextInt();
        if(opcion == 1){
            System.out.println("1. Llenar Aleatorio");
            System.out.println("2. Llenar con Ingreso de numeros");
            opcion = teclado.nextInt();
            if(opcion == 1)
                for(int i=0; i<cantidad; i++)
                    this.adiUltimo((int)(Math.random()*10));
            if(opcion == 2){
                for(int i=0; i<cantidad; i++){
                    System.out.print("DIGITE UN NUMERO: ");
                    this.adiUltimo(teclado.nextInt());
//                    System.out.println("");
                }
            }
        }
        if(opcion == 2){
            System.out.println("1. Llenar Aleatorio");
            System.out.println("2. Llenar con Ingreso de numeros");
            opcion = teclado.nextInt();
            if(opcion == 1)
                for(int i=0; i<cantidad; i++)
                    this.adiPrimero((int)(Math.random()*10));
            if(opcion == 2){
                for(int i=0; i<cantidad; i++){
                    System.out.print("DIGITE UN NUMERO: ");
                    this.adiPrimero(teclado.nextInt());
//                    System.out.println("");
                }
            }
        }
    }
    
    public void max_min(){
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        nodo r; r= this.p;
        while(r != null){
            if(max < r.getDato()) max = r.getDato();
            if(min > r.getDato()) min = r.getDato();        
            r = r.getSig();
        }
        System.out.println("Valor Maximo: "+max);
        System.out.println("Valor Minimo: "+min);
    }
    
    public void eliMayor(int x){
        if(!this.estaVacia()){
            nodo n, r;
            int cantNodos = 1;
            r = this.p;
            while(r.getSig() != null){
                r = r.getSig();
                cantNodos++;
            }
            while(cantNodos > 0){
                n = this.p;
                if(this.p.getDato() < x){
                    this.p = this.p.getSig();
                    r.setSig(n);
                    n.setSig(null);
                    r = r.getSig();
                }else{
                    this.p = this.p.getSig();
                    n.setSig(null);
                }
                cantNodos--;
            }
        }else System.out.println("LISTA VACIA");
    }
    
    //varianza
    public void varianza(){
        int n=0;
        double sum=0, e=0, r2=0, rf=0,r3=0;
        
        nodo r; r= this.p;   
        nodo t; t=this.p;
        while(r != null){
            sum=sum+r.getDato();
            r = r.getSig();
            n=n+1;
        }
        e=sum/n;
        System.out.println("la suma y divisiion es:  "+e);

        sum=0;
        while(t != null){
            r2=t.getDato()-e;
            System.out.println("r2 resta de cada valor: " +r2);
            r3=Math.pow((r2), 2);
            System.out.println("elevado: "+r3);
            sum=sum+r3;
            System.out.println("suma d e todo: " +sum);
            t = t.getSig();
        }System.out.println("ajsdjad: " +sum);
        
        rf=sum/n;
        System.out.println("la varianza es: " +Math.round(rf*100.0)/100.0);
    }
}
