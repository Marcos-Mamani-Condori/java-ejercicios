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
public class rectangulo {
    private int base;
    private int altura;
    private String color;
    //constructor 1
    public rectangulo (){
        this.altura=0;
        this.base=0;
        this.color="";
    }
//CONSTRUCTOR 2
    public rectangulo(int base, int altura, String color) {
        this.base = base;
        this.altura = altura;
        this.color = color;
    }
public void area(){
    int a= this.getAltura()*this.getBase();
    System.out.println("AREA DEL RECTANGULO " +this.getColor()+" ES DE " +a);
}
public void perimetro (){
    int p =2*(this.getAltura()+this.getBase());
    System.out.println("PERIMETRO DEL RECTANGULO " +this.getColor()+" ES DE " +p);
}
    public int getBase() {
        return base;
    }

    public void setBase(int base) {
        this.base = base;
    }

    public int getAltura() {
        return altura;
    }

    public void setAltura(int altura) {
        this.altura = altura;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
    
}
