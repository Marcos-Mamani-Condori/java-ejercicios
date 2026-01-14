package tarea;

/**
 *
 * @author MARCOS
 */
public class mascota {
    private String nombre;
    private String raza;
    //constructor 1
    public mascota(){
        this.nombre="";
        this.raza="";
    }
    //constructor 2
    public mascota (String nombre, String raza){
        this.nombre=nombre;
        this.raza=raza;
    }
    //gets
    public String getnombre(){
        return this.nombre;
    }
    public String getraza () {
        return this.raza;
    }
    //sets
    public void setnombre (String nombre){
        this.nombre=nombre;
    }
    public void setraza (String raza){
        this.raza=raza;
    }
}
