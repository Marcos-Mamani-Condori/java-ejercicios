package tarea;
import tarea.automovil;
/**
 *
 * @author MARCOS
 */
public class mainauto {
    public static  void main (String [] args){
        //creando los 5 automoviles con los 2 constructores creados en la clase automovil
        automovil a1 = new automovil();
        automovil a2 = new automovil();
        automovil a3 = new automovil(255,"toyota");
        automovil a4 = new automovil(55, "jaguar");
        automovil a5 = new automovil(888,"maserati");
        a1.setmodelo(256);
        a1.setmarca("alfa romero");
        a2.setmodelo(456);
        a2.setmarca("alpine");
// hallar el mas antiguo de los 5 modelos
     if (a1.getmodelo()<a2.getmodelo() && a1.getmodelo()<a3.getmodelo() && a1.getmodelo()<a4.getmodelo()
             && a1.getmodelo()<a5.getmodelo()){
         System.out.println("el automovil mas antiguo es: " +a1.getmarca());
     }
     else if (a2.getmodelo()<a1.getmodelo()&& a2.getmodelo()<a3.getmodelo()&& a2.getmodelo()<a4.getmodelo()
             && a1.getmodelo()<a2.getmodelo()){
         System.out.println("el automovil mas antiguo es: " +a2.getmarca());
     }
     else if (a3.getmodelo()<a1.getmodelo()&& a3.getmodelo()<a2.getmodelo() && a2.getmodelo()<a4.getmodelo()
             && a2.getmodelo()<a5.getmodelo()){
         System.out.println("el automovil mas anitugo es: " +a3.getmarca());
     }
     else if (a4.getmodelo()<a1.getmodelo()&& a4.getmodelo()<a2.getmodelo() && a4.getmodelo()<a3.getmodelo()
             && a4.getmodelo()<a5.getmodelo()){
         System.out.println("el automovil mas antiguo es: " +a4.getmarca());
     }
     else {
         System.out.println("el automovil mas antiguo es; " +a5.getmarca());
     }
    }
}
