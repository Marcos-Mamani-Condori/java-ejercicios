
import javax.swing.JOptionPane;


public class lista_estudiante {

    private nodo_estudiante p;

    public lista_estudiante() {
        this.p = null;
    }
    //cantidad de nodos
    public int cantidadNodos() {
        nodo_estudiante aux = this.getP();
        int cantidad = 0;
        if (aux == null) {
            cantidad = 0;
        } else {
            while (aux != null) {
                cantidad++;
                aux = aux.getSig();
            }
        }
        return cantidad;
    }
    //adicionar primero

    public void adiprimero() {
        nodo_estudiante x = new nodo_estudiante();
        x.llenar();
        if (this.getP() == null) {
            this.p = x;
        } else {
            x.setSig(this.getP());
            this.p = x;
        }
    }
    public void adiprimero(int codigo, String perdedor,String ganador,String fecha) {
        nodo_estudiante x = new nodo_estudiante();
        x.llenar(codigo,perdedor,ganador, fecha);
        if (this.getP() == null) {
            this.p = x;
        } else {
            x.setSig(this.getP());
            this.p = x;
        }
    }
    //generar edad random
    
    //adicinar ultimo
    public void adiultimo(int codigo,String perdedor,String ganador,String fecha) {
        nodo_estudiante x = new nodo_estudiante();
        x.llenar(codigo, perdedor, ganador, fecha);
        if (this.p == null) {
            this.adiprimero();
        } else {
            nodo_estudiante aux = this.getP();
            while (aux.getSig() != null) {
                aux = aux.getSig();
            }
            aux.setSig(x);
        }
    }
    //adicinar ultimo
//    public void adiultimo() {
//        nodo_estudiante x = new nodo_estudiante();
//        x.llenar();
//        if (this.p == null) {
//            this.adiprimero();
//        } else {
//            nodo_estudiante aux = this.getP();
//            while (aux.getSig() != null) {
//                aux = aux.getSig();
//            }
//            aux.setSig(x);
//        }
//    }
    //esta vacio
    public boolean estaVacia() {
        return this.getP() == null;
    }
    //eliprimero
    public nodo_estudiante eliPrimero() {
        if (this.estaVacia()) {
            JOptionPane.showMessageDialog(null, "Esta vacio");
        } else {
            nodo_estudiante aux = this.getP();
            this.p = aux.getSig();
            return aux;
        }
        return null;
    }
    //eliminar ultimo
    public nodo_estudiante eliultimo() {
        nodo_estudiante ultimo = null;
        if (this.estaVacia()) {
            JOptionPane.showMessageDialog(null, "Esta vacio");
        } else {
            if (this.p.getSig() == null) {
                ultimo = this.getP();
                this.p = null;
            } else {
                nodo_estudiante penultimo = null;
                ultimo = this.getP();
                while (ultimo.getSig() != null) {
                    penultimo = ultimo;
                    ultimo = ultimo.getSig();
                }
                penultimo.setSig(null);

            }
        }
        return ultimo;
    }
    //eliminar una posicion
    public nodo_estudiante eliPosicion(int k) {
        nodo_estudiante aux2 = this.getP(), aux3 = this.getP();
        int cantNodos = this.cantidadNodos(), i;
        if (k == 0) {
            System.out.println("NO SE PUEDE ELIMINAR");
        }
        if (k == 1) {
            aux2 = this.eliPrimero();
        }
        if (cantNodos == k) {
            aux2 = this.eliultimo();
        }
        if (k > cantNodos) {
            System.out.println("NO SE PUEDE ELIMINAR");
        }
        if (k > 1 && k < cantNodos) {
            i = 1;
            while (i < k) {
                aux3 = aux2; // aux3 esta una posicion antes de aux2
                aux2 = aux2.getSig(); //aux2 = k
                i++;
            }
            aux3.setSig(aux2.getSig());
            aux2.setSig(null);
        }
        return aux2;
    }
//mostrar

    public void mostrar() {
        nodo_estudiante aux;
        aux = this.getP();
        while (aux != null) {
//            System.out.print("["+aux.getCodigo()+" "+aux.getNombres()+" "+aux.getEdad()+" "+aux.getEmail()+"]");
//            System.out.print("[" + aux.getCodigo() + " " + aux.getNombres() +" "+aux.getApellidos()+ " "+aux.getCi()+" " + aux.getEdad() + "]");
//            System.out.print(" -> ");
            aux.mostrar();
            aux = aux.getSig();
        }
        System.out.print("null \n");
    }
    
    //METODO PARA ELICODIGO
    

    public nodo_estudiante getP() {
        return p;
    }

    public void setP(nodo_estudiante p) {
        this.p = p;
    }

}
