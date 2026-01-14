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

    public class isocelesherencia extends triangulo{
   //sin atributos 
    //constructor 
    public isocelesherencia(){
        super();
    }
    //constructor 2
    public isocelesherencia(int lado1, int lado2,int base, int altura, String color){
        super(lado1,lado2,base,altura,color);
    }//metodos
    public void area(){
        double t=this.getBase();
        double a= (Math.pow(this.getBase(), 2))/4;
        double a2=Math.pow(this.getAltura(), 2);
        double aa=a-a2;
        double aaa=(aa)*-1;
        double a3=t*(Math.sqrt(aaa));
        float a4=(float)a3/2;
        System.out.println("el area del isoceles es: " +a4);
    }
    
}
