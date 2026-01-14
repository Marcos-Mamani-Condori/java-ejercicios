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
  public class trianguloequilateroher extends triangulo{
   //sin atributos 
    //constructor 
    public trianguloequilateroher(){
        super();
    }
    //constructor 2
    public trianguloequilateroher(int lado1, int lado2,int base, int altura, String color){
        super(lado1,lado2,base,altura,color);
    }//metodos
    public void area(){
        double r=Math.sqrt(3)/4;
        double f=Math.pow(this.getLado2(), 2);
        double ff=r*f;
        System.out.println("el area del equilatero es: " +ff);
    }}
