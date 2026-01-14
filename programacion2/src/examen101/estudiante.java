/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package examen101;

import java.util.Scanner;

/**
 *
 * @author MARCOS
 */
public class estudiante {
    private String codigo;
    private String nombres;
    private String apellidos;
    private String cedula_identidad;
    private String direccion;
    private int numero_telf;
    private String correo_electronico;
    private int edad;
    //constructor 1
    public estudiante() {
        this.edad=0;
        this.codigo = "";
        this.nombres = "";
        this.apellidos = "";
        this.cedula_identidad = "";
        this.direccion = "";
        this.numero_telf = 0;
        this.correo_electronico = "";
    }
    //constructor 2
    public estudiante(int edad,String codigo, String nombres, String apellidos, String cedula_identidad, String direccion, int numero_telf, String correo_electronico) {
        this.edad = edad;
        this.codigo = codigo;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.cedula_identidad = cedula_identidad;
        this.direccion = direccion;
        this.numero_telf = numero_telf;
        this.correo_electronico = correo_electronico;
    }
// get-set
    
    public String getCorreo_electronico() {
        return correo_electronico;
    }

    public void setCorreo_electronico(String correo_electronico) {
        this.correo_electronico = correo_electronico;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getCedula_identidad() {
        return cedula_identidad;
    }

    public void setCedula_identidad(String cedula_identidad) {
        this.cedula_identidad = cedula_identidad;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public int getNumero_telf() {
        return numero_telf;
    }

    public void setNumero_telf(int numero_telf) {
        this.numero_telf = numero_telf;
    }
    //metodo llenar
     public void llenar () {
        Scanner entrada = new Scanner (System.in);
        System.out.println("DIGITE LOS DATOS DE LA PERSONA: ---------");
        System.out.print("DIGITE LOS NOMBRES: \t");
        this.setNombres(entrada.nextLine());        
        System.out.print("DIGITE LOS APELLIDOS: \t");
        this.setApellidos(entrada.nextLine());
        System.out.print("DIGITE LA CEDULA: \t");
        this.setCedula_identidad(entrada.nextLine());
        System.out.print("DIGITE LA DIRECCION: \t");
        this.setDireccion(entrada.next());
        System.out.print("DIGITE EL TELEFONO CELULAR: \t");
        this.setNumero_telf(entrada.nextInt()); 
        System.out.print("DIGITE LA EDAD: \t");
        this.setEdad(entrada.nextInt()); 
        System.out.print("DIGITE EL CORREO: \t");
        this.setCorreo_electronico(entrada.next());
         System.out.println("");
        System.out.println("----------------------");
    }
     //mostrar datos de la persona
    public void mostrar(){
        System.out.println("LOS DATOS DE LA PERSONA SON:          ");
        System.out.println("CODIGO: " +this.getCodigo());
        System.out.println("NOMBRES: "+this.getNombres().toUpperCase());
        System.out.println("APELLIDOS: " +this.getApellidos().toUpperCase());
        System.out.println("CEDULA: " +this.getCedula_identidad().toUpperCase());
        System.out.println("DIRECCION: " +this.getDireccion().toUpperCase());
        System.out.println("NUMERO DE TELEFONO CELULAR: " +this.getNumero_telf());
        System.out.println("CORREO ELECTRONICO: " +this.getCorreo_electronico().toUpperCase());
        System.out.println("EDAD: " +this.getEdad());
        System.out.println("-------------------------------------");
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }
}
