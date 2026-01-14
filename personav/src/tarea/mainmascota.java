package tarea;
import tarea.mascota;
/**
 *
 * @author MARCOS
 */
public class mainmascota {
 public static void main (String []args){
     //creando 5 objetos de mascota
     mascota m1 = new mascota ("rocky", "pequines");
     mascota m2 = new mascota ("max", "mastin español");
     mascota m3 = new mascota ("toby", "decogarden");
     mascota m4 = new mascota ("lucas", "san bernardo");
     mascota m5 = new mascota ("bruno", "westie");
     System.out.println("nombre: " +m1.getnombre()+ "\t raza: " +m1.getraza());
     System.out.println("nombre: " +m2.getnombre()+ "\t raza: " +m2.getraza());
     System.out.println("nombre. " +m3.getnombre()+ "\t raza: " +m3.getraza());
     System.out.println("nombre: " +m4.getnombre()+ "\t raza: " +m4.getraza());
     System.out.println("nombre: " +m5.getnombre()+ "\t raza: " +m5.getraza());
 }   
}
