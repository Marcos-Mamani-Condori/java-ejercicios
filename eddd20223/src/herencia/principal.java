/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package herencia;

/**
 *
 * @author MARCOS
 */
public class principal {
    public static void main(String[] args) {
        triangulo t = new triangulo();
        isocelesherencia i = new isocelesherencia();
        trianguloequilateroher e = new trianguloequilateroher();
        int lado1=12,lado2=12,base=25,altura=13;
        String color="rosado";
        if(lado1==lado2 && lado1==base &&lado2==lado1 &&lado2==base &&base==lado1&&base==lado2){
            //equilatero
            System.out.println("el triangulo es equilatero");
        e.setLado1(lado1);
            e.setLado2(lado2);
        e.setBase(base);
        e.setAltura(altura);
        e.area();
        }
        if(lado1==lado2 && lado1!=base &&lado2!=base){
            System.out.println("el triangulo es isoceles");
        //isoceles
        i.setLado1(lado1);
            i.setLado2(lado2);
        i.setBase(base);
        i.setAltura(altura);
        i.area();
        }
    }
}
