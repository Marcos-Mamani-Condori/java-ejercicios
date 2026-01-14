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
public class cuadrado {
    private int lado;
    private String color;
    //constructor 1
    public cuadrado (){
       this.lado=0;
       this.color="";
    }
//constructor 2
    public cuadrado(int lado, String color) {
        this.lado = lado;
        this.color = color;
    }
public void area(){
    int a= this.getLado()*this.getLado();
    System.out.println("EL AREA DEL CUADRADO " +this.getColor()+ " ES " +a);
}
public void perimetro(){
    int p = 4 *this.getLado();
    System.out.println("EL PERIMETRO DEL CUADRADO " +this.getColor()+ " ES " +p);
}
    public int getLado() {
        return lado;
    }

    public void setLado(int lado) {
        this.lado = lado;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
    
}
    
