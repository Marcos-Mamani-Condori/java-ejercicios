package persona;

/**
 *
 * @author MARCOS
 */
public class persona {
    //los atributos del objeto
    private String nombre;
    private int edad;
    //metodos
    //* constructor
    public persona () {
        this.nombre = "";
        this.edad = 0;
    }
    //* constructor 2
    public persona (String nombre, int edad){
        this.nombre = nombre;
        this.edad = edad;
    }
    //** set ---- agarra datos
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public void setEdad (int edad){
        this.edad=edad;
    }
    //** get ---- devuelven datos
    public String getNombre(){
        return this.nombre;
    }
    public int getEdad (){
        return this.edad;
    }
}
