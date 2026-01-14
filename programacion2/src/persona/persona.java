package persona;
import java.util.Scanner;
import javax.swing.JOptionPane;
import validar.validar;
public class persona {
   private String nombre;
   private String ap_paterno;
   private String ap_materno;
   private String ci;
   private int telf_celular;
   private String correo;
//constructor con parametros
    public persona(String nombre, String ap_paterno, String ap_materno, String ci, int telf_celular, String correo) {
        this.nombre = nombre;
        this.ap_paterno = ap_paterno;
        this.ap_materno = ap_materno;
        this.ci = ci;
        this.telf_celular = telf_celular;
        this.correo=correo;
    }
    //constructor sin parametros
   public persona() {
        this.nombre = "";
        this.ap_paterno = "";
        this.ap_materno = "";
        this.ci = "";
        this.telf_celular = 0;
        this.correo="";
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getAp_paterno() {
        return ap_paterno;
    }

    public void setAp_paterno(String ap_paterno) {
        this.ap_paterno = ap_paterno;
    }

    public String getAp_materno() {
        return ap_materno;
    }

    public void setAp_materno(String ap_materno) {
        this.ap_materno = ap_materno;
    }

    public String getCi() {
        return ci;
    }

    public void setCi(String ci) {
        this.ci = ci;
    }

    public int getTelf_celular() {
        return telf_celular;
    }

    public void setTelf_celular(int telf_celular) {
        this.telf_celular = telf_celular;
    }  
    //metodo llenar
    public void llenar () {
        Scanner entrada = new Scanner (System.in);
        System.out.println("DIGITE LOS DATOS DE LA PERSONA: ---------");
        System.out.print("DIGITE EL NOMBRE: \t");
        this.setNombre(entrada.nextLine());        
        System.out.print("DIGITE EL APELLIDO PATERNO: \t");
        this.setAp_paterno(entrada.nextLine());
        System.out.print("DIGITE EL MATERNO: \t");
        this.setAp_materno(entrada.nextLine());
        System.out.print("DIGITE EL NUMERO DE CI: \t");
        this.setCi(entrada.nextLine());
        System.out.print("DIGITE EL TELEFONO CELULAR: \t");
        this.setTelf_celular(entrada.nextInt()); 
        System.out.print("DIGITE EL CORREO: \t");
        this.setCorreo(entrada.nextLine());
        System.out.println("----------------------");
    }
    //mostrar datos de la persona
    public void mostrar(){
        System.out.println("LOS DATOS DE LA PERSONA SON:          ");
        System.out.println("NOMBRE: "+this.getNombre());
        System.out.println("APELLIDO PATERNO: " +this.getAp_paterno());
        System.out.println("APELLIDO MATERNO: " +this.getAp_materno());
        System.out.println("NUMERO DE CI: " +this.getCi());
        System.out.println("NUMERO DE TELEFONO CELULAR: " +this.getTelf_celular());
        System.out.println("CORREO ELECTRONICO: " +this.getCorreo());
        System.out.println("-------------------------------------");
    }
}
