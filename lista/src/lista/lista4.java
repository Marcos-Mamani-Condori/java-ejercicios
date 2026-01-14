package lista;
import java.util.ArrayList;
import java.util.List;
import objetos.estudiante;
public class lista4 {
    public static void main(String []args){
        List<estudiante> nombres = new ArrayList<estudiante>();
        for (int i = 0; i < 3; i++) {
            estudiante e1 = new estudiante();
            e1.adicionar();
            nombres.add(e1);
        }
        //mostrar
        estudiante aux = new estudiante();
        while (!nombres.isEmpty()){
            aux = nombres.remove(0);
            aux.mostrar();
        }
    }
            
}
