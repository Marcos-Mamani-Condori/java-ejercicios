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
    private int lado3;
    public triangulo(){
        this.lado1=0;
        this.lado2=0;
        this.lado3=0;
        this.perimetro=0;
    }

    public triangulo(int lado1, int lado2, int lado3) {
        this.lado1 = lado1;
        this.lado2 = lado2;
        this.lado3 = lado3;
    }

    public int getPerimetro() {
        return perimetro;
    }
    public void perimetro (){
        int p = this.getLado1()+this.getLado2()+this.getLado3();
        this.setPerimetro(p);
        System.out.println("EL PERIMETRO DEL TRIANGULO ES: " +p);
    }
public void area(){
    double s;
    s=this.getPerimetro()/2;
    double a = Math.sqrt(s*(s-this.getLado1())*(s-this.getLado2())*(s-this.getLado3()));
    System.out.println("EL AREA DEL TRIANGULO ES: " +a);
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

    public int getLado3() {
        return lado3;
    }

    public void setLado3(int lado3) {
        this.lado3 = lado3;
    }

    public void setPerimetro(int perimetro) {
        this.perimetro = perimetro;
    }
    
}
