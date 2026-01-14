package tarea;

/**
 *
 * @author MARCOS
 */
public class automovil {
    private int modelo;
    private String marca;
    //constructor 1
    public automovil (){
        this.modelo=0;
        this.marca="";
    }
    //constructor 2
    public automovil (int modelo, String marca){        
        this.modelo=modelo;
        this.marca=marca;
    }
    //gets
    public int getmodelo (){
        return this.modelo;
    }
    public String getmarca (){
        return this.marca;
    }
    //sets
    public void setmodelo (int modelo){
        this.modelo=modelo;
    }
    public void setmarca (String marca){
        this.marca=marca;
    }
}
