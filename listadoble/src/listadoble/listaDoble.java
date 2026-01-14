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
public class listaDoble {

    private nododoble p;

    //constructor
    public listaDoble() {
        this.p = null;
    }
// verificar si las listas estan vacias

    public boolean estavacia() {
        return this.getP() == null;
    }

    // adicionar un nodo doble al principio
    public void adiPrimero(int dato__numerico) {
        nododoble x = new nododoble();
        x.setNumero(dato__numerico);
        if (this.estavacia()) {
            this.setP(x);
        } else {
            x.setDer(p);
            p.setIzq(x);
            this.setP(x);
        }
    }

    // adicionar un nodo doble a la ultima posicion
    public void adiUltimo(int dato_numerico) {
        nododoble x = new nododoble();
        x.setNumero(dato_numerico);
        if (this.estavacia()) {
            this.setP(x);
        } else {
            while (p.getDer() != null) {
                p = p.getDer();
            }
            x.setIzq(p);
            p.setDer(x);
            this.setP(x);
            while (p.getIzq() != null) {
                p = p.getIzq();
            }
        }
    }

    //cantidad de nodos
    public int cantidadnodos() {
        int contador = 0;
        nododoble aux = this.getP();
        while (aux != null) {
            contador++;
            aux = aux.getDer();
        }
        return contador;
    }

    public void nodoseleccionado(int posicion, int dato_numerico) {
        int contador = 0;
        while (contador < posicion - 2) {
            p = p.getDer();
            contador++;
        }
        nododoble x = new nododoble();
        x.setNumero(dato_numerico);
        x.setDer(p.getDer());
        p.getDer().setIzq(x);
        x.setIzq(p);
        p.setDer(x);
        while (p.getIzq() != null) {
            p = p.getIzq();
        }
    }

    //adicionar un nodo en la posicion indicada
    public void adikesimo(int posicion, int dato_numerico) {
        if (!(posicion < 1)) {
            if (!(posicion >= this.cantidadnodos())) {
                /*
                llamamos a la clase posicion seleccionada para añadir el nodo a la posicion que queramos si la 
                posicion introducida por el usuario no supera o es menor a la cantidad de nodos
                 */
                this.nodoseleccionado(posicion, dato_numerico);
            } else {
                this.adiUltimo(dato_numerico);
            }
        } else {
            this.adiPrimero(dato_numerico);

        }
    }

    //mostrar elementos de la lista doble
    public void mostrar() {

        while (p.getDer() != null) {
            System.out.print("<- ");
            System.out.print(p.getNumero());
            System.out.print(" -> ");
            p = p.getDer();
        }
        System.out.print(" <- ");
        System.out.print(p.getNumero());
        System.out.print(" ->");

        System.out.println("");
        while (p.getIzq() != null) {
            p = p.getIzq();
        }

    }

    //eliminar primero
    public nododoble eliPrimero() {
        nododoble aux = this.getP();
        if (!this.estavacia()) {
            if (this.cantidadnodos() == 1) {
                this.setP(null);
            } else {
                p = p.getDer(); //avanzo p 
                p.setIzq(null);
                aux.setDer(null);
            }
        }
        return aux;

    }
// eliminar el ultimo nodo

    public nododoble eliUltimo() {
        nododoble aux = this.getP();
        if (!this.estavacia()) {
            if (this.cantidadnodos() == 1) {
                this.eliPrimero();
            } else {
                while (p.getDer() != null) {
                    p = p.getDer();
                }
                aux = p;
                p = p.getIzq();
                aux.setIzq(null);
                p.setDer(null);
                while (p.getIzq() != null) {
                    p = p.getIzq();
                }
            }
        }
        return aux;
    }

    //eli kesimo nodo
    public nododoble elikesimo(int posicion) {
        nododoble aux = this.getP();
        int contador = 0;
        if (!this.estavacia()) {
            if (this.cantidadnodos() == 1) {
                this.eliPrimero();
            } else {
                while (contador < posicion - 2) {
                    p = p.getDer();
                    contador++;
                }

                aux.setDer(p.getDer());
                p.getDer().setIzq(null);
                aux.setIzq(p);
                p.setDer(aux);

                while (p.getIzq() != null) {
                    p = p.getIzq();
                }
            }
        }
        return aux;
    }

    public int mayor() {
        int contador = 0;
        int mayor = 0;
        nododoble aux = this.getP();

        while (contador < this.cantidadnodos()) {

            if (aux.getNumero() > mayor) {

                mayor = aux.getNumero();

            }
            aux = aux.getDer();
            contador++;
        }

        System.out.println("la cantidad de nodos son: " + this.cantidadnodos());
        System.out.println("el mayor es: " + mayor);

        return mayor;
    }
//mostrar kesimo

    public nododoble mostrarkesimo(int posicion) {
        nododoble aux = this.getP();
        int contador = 0;
        if (!this.estavacia()) {
            if (posicion-1 > this.cantidadnodos()) {
                while (contador==8) {
                    aux= aux.getDer();
                    contador++;
                }
                System.out.println("la posicion seleccionada es: " +posicion +"no existe asi que se seleccionara la ultima posicion: " +aux.getNumero());

            } else {
                while (contador < posicion - 1) {
                    aux = aux.getDer();
                    contador++;
                }
                System.out.println("la posicion seleccionada es: " +posicion +" con el numero de: " +aux.getNumero());

                while (aux.getIzq() != null) {
                    aux = aux.getIzq();
                }
            }
        }
        return aux;
    }

    // getters and setters
    public nododoble getP() {
        return p;
    }

    public void setP(nododoble p) {
        this.p = p;
    }
//invertir lista
    //mostrar kesimo
    //elikesimo
    //mostrar mayor
}
