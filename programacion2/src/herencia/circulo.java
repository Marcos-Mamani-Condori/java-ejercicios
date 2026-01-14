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
public class circulo {
    private int radio;
    private String color;
    //constructor 1
    public circulo(){
        this.radio=0;
        this.color="";
    }
//constructor 2
    public circulo(int radio, String color) {
        this.radio = radio;
        this.color = color;
    }
public void aera (){
    double a = (Math.PI * this.getRadio()*this.getRadio());
    System.out.println("EL AREA DEL CIRCULO " +this.color + " ES " +a);
}
public void perimetro(){
    double p= (2*Math.PI)*this.getRadio();
    System.out.println("EL PERIMETRO DEL CIRCULO " +this.color + " ES " +p);
}
    public int getRadio() {
        return radio;
    }

    public void setRadio(int radio) {
        this.radio = radio;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
    
}
