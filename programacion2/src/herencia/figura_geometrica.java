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
public class figura_geometrica {
    private int lado;
    private String color;
    public figura_geometrica(){
        this.lado=0;
        this.color="";
    }

    public figura_geometrica(int lado, String color) {
        this.lado = lado;
        this.color = color;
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
