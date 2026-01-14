/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package lista;

/**
 *
 * @author MARCOS
 */
public class Lista {
    private nodo p;
    //constructor
    public Lista(){
        this.p=null;
    }

    public nodo getP() {
        return p;
    }

    public void setP(nodo p) {
        this.p = p;
    }
    //metodo verificar si la lista esta vacia
    public boolean estavacia (){
        if (this.getP() == null){
            return true;
        }
        else 
            return false;
    }
    //metodos mostrar maxz min 
    //clase nodo
    class nodo{
    private int codigo;
    private String nombre;
    private nodo sig;
    //constructor
    public nodo(){
        this.codigo=0;
        this.nombre="";
        this.sig=null;
    }
    //gets set

        public int getCodigo() {
            return codigo;
        }

        public void setCodigo(int codigo) {
            this.codigo = codigo;
        }

        public String getNombre() {
            return nombre;
        }

        public void setNombre(String nombre) {
            this.nombre = nombre;
        }

        public nodo getSig() {
            return sig;
        }

        public void setSig(nodo sig) {
            this.sig = sig;
        }
    
}
}
