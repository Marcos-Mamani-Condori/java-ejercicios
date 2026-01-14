package principal;
import vector.vector;
/**
 *
 * @author MARCOS
 */
public class principal {
    public static void main (String [] args){
        //instanciar un vector 
        vector v1 = new vector();
        vector v2 = new vector(8);
        //usar el metodo llenar 
        v1.llenar();
        v2.llenar();
        //usar metodo mostrar
        v1.mostrar();
        v2.mostrar();
    }
}
