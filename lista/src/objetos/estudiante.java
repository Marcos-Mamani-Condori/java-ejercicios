package objetos;
import java.util.Scanner;
public class estudiante {
    private int codigo;
    private String nombre;
    private int edad;
public estudiante(){
    this.codigo=0;
    this.nombre="";
    this.edad=0;
}
//adicionar
public void adicionar(){
    Scanner entrada = new Scanner (System.in);
    System.out.print("DIGITA EL CODIGO: ");
    this.setCodigo(entrada.nextInt());
    System.out.print("DIGITA EL NOMBRE: ");
    this.setNombre(entrada.next());
    System.out.print("DIGITA LA EDAD: ");
    this.setEdad(entrada.nextInt());
}
//mostrar
public void mostrar(){
    System.out.println("DATOS DEL ESTUDIANTE: ---------------");
    System.out.println("CODIGO: " +this.getCodigo());
    System.out.println("NOMBRE: " +this.getNombre());
    System.out.println("EDAD: " +this.getEdad());
}
//getters setters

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

    public int getEdad() {
        return edad;
    }
    
    public void setEdad(int edad) {
        this.edad = edad;
    }

}
