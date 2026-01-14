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
public class triangulo {
    
    private int perimetro;
    private int lado1;
    private int lado2;
    private int base;
    private int altura;
    private String color;
    public triangulo(){
        this.lado1=0;
        this.lado2=0;
        this.perimetro=0;
        this.base=0;
        this.altura=0;
        this.color="";
    }

    public triangulo(int lado1, int lado2,int base, int altura, String color) {
        this.lado1 = lado1;
        this.lado2 = lado2;
        this.base=base;
        this.altura=altura;
        this.color=color;
    }

    public int getPerimetro() {
        return perimetro;
    }
    public void perimetro (){
        int p = this.getLado1()+this.getLado2()+this.getBase();
        this.setPerimetro(p);
        System.out.println("EL PERIMETRO DEL TRIANGULO ES: " +p);
    }
public void area(){
    double s;
    s=(this.getBase()*this.getAltura())/2;
    System.out.println("el area del triangulo es: " +s);
}
    public int getLado1() {
        return lado1;
    }

    public void setLado1(int lado1) {
        this.lado1 = lado1;
    }

    public int getLado2() {
        return lado2;
    }

    public void setLado2(int lado2) {
        this.lado2 = lado2;
    }

   

    public void setPerimetro(int perimetro) {
        this.perimetro = perimetro;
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
