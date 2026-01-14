package principal;

import persona.persona;

/**
 *
 * @author MARCOS RODRIGO MAMANI CONDORI
 */
public class main {

    public static void main(String[] args) {
        // instanciar un objeto[new]
        persona p1 = new persona();
        // trabajar con el objeto
        p1.setNombre("ANA MARIA");
        p1.setEdad(26);
        System.out.println("NOMBRE: " + p1.getNombre());
        System.out.println("EDAD: " + p1.getEdad());
        //otro objeto 
        persona q1 = new persona("luis", 30);
        System.out.println("NOMBRE: " + q1.getNombre());
        System.out.println("EDAD: " + q1.getEdad());
        // ¿quien tiene la menor edad?
        if (p1.getEdad() > q1.getEdad()) {
            System.out.println("EL MAYOR ES;  " + p1.getNombre());
        } else {
            System.out.println("EL MAYOR ES: " + q1.getNombre());
        }
        //quien tiene menos caracteres en el nombre
        if (p1.getNombre().length() > q1.getNombre().length()) {
            System.out.println(q1.getNombre() + " TIENE MENOS CARACTERES");
        } else {
            System.out.println(p1.getNombre() + " TIENE MENOS CARACTERES");
        }
        //otro objeto
        persona r1 = new persona("MARCOS RODRIGO", 1);
        if (p1.getEdad()>q1.getEdad()){
            if (p1.getEdad()>r1.getEdad()){
                System.out.println("el mayor es luis");
            }else {
                System.out.println("el mayor es marcos rodrigo");}
        }else if (q1.getEdad()>r1.getEdad()){
            System.out.println("el mayor es ana maria");
        }else {
            System.out.println("el mayor es marcos rodrigo");
        }
        }
    }

