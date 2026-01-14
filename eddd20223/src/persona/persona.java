/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package persona;
import java.util.Scanner;
/**
 *
 * @author MARCOS
 */
public class persona {
    private String nombre;
    private String ap_paterno;
    private String ap_materno;
    private int edad;
    private String cedula;
    private String  direccion;
    private int telefono;
    private String sexo;
    private String ocupacion;
    private String estado_civil;
    //constructor con parametros
    public persona(String nombre, String ap_paterno, String ap_materno, int edad, String cedula, String direccion, int telefono, String sexo, String ocupacion, String estado_civil) {
        this.nombre = nombre;
        this.ap_paterno = ap_paterno;
        this.ap_materno = ap_materno;
        this.cedula=cedula;
        this.direccion=direccion;
        this.edad=edad;
        this.sexo=sexo;
        this.telefono=telefono;
        this.ocupacion=ocupacion;
        this.estado_civil=estado_civil;
    }
    //constructor sin parametros
    //PARA PEDIR DATOS 
    public persona() {
        this.nombre = "";
        this.ap_paterno = "";
        this.ap_materno = "";
        this.cedula="";
        this.direccion="";
        this.edad=0;
        this.sexo="";
        this.telefono=0;
        this.ocupacion="";
        this.estado_civil="";
    }
    public static void main(String[] args) {
                        
        Scanner entrada= new Scanner(System.in);
        persona p1 = new persona();
        System.out.println
                //SU NOMBRE ES PARA EL USUARO
        ("ESCRIBA SU NOMBRE POR FAVOR: ");
        p1.setNombre(entrada.next());
        //SU APELLIDO PATERNO
        System.out.println
        ("ESCRIBA SU AP_PATERNO: "); 
        //SU APPELLIDO MATERNO
        p1.setAp_paterno(entrada.next());
        System.out.println
        ("ESCRIBA SU AP_MATERNO: ");
        //
        p1.setAp_materno(entrada.next());
        System.out.println
                //SU CEDULA
        ("ESCRIBA SU CI: ");
        p1.setCedula(entrada.next());
        System.out.println
                //SU DIRECCION
        ("ESCRIBA SU DIRECCION: ");
        p1.setDireccion(entrada.next());
        System.out.println
                //SU EDAD
        ("ESCRIBA SU EDAD: ");
        p1.setEdad
        (entrada.nextInt());
        System.out.println
                //SU SEXO
        ("ESCRIBA SU SEXO: ");
        p1.setSexo
        (entrada.next());
        System.out.println
                //SU TELEFONO
        ("ESCRIBA SU NUMERO DE TELEFONO: ");
        p1.setTelefono
        (entrada.nextInt());
        System.out.println
                //SU OCUPACINO
        ("ESCRIBA SU OCUPACION; ");
        p1.setOcupacion(entrada.next());
        System.out.println
                //SU ESTADO CIVIL
        ("ESCRIBA SU ESTADO CIVIL: ");
        p1.setEstado_civil(entrada.next());
        
        System.out.println("");
        System.out.println("");
        System.out.println("EL USUARIO: " 
                +p1.getNombre()+" "
                +p1.getAp_paterno()+" "
                +p1.getAp_materno()+
                " CON LA EDAD: " 
                +p1.getEdad()+" con el genero: "
                +p1.getSexo());
    }
//SUS GETTERS Y SETTERS 
    //DEL LOS ATRIBUTOS DEL USUARIO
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

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public String getOcupacion() {
        return ocupacion;
    }

    public void setOcupacion(String ocupacion) {
        this.ocupacion = ocupacion;
    }

    public String getEstado_civil() {
        return estado_civil;
    }

    public void setEstado_civil(String estado_civil) {
        this.estado_civil = estado_civil;
    }
    
}
