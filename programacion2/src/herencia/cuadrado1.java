package herencia;
public class cuadrado1 extends figura_geometrica{
   //sin atributos 
    //constructor 
    public cuadrado1 (){
        super();
    }
    //constructor 2
    public cuadrado1(int lado, String color){
        super(lado, color);
    }//metodos
    public void area(){
        int a = this.getLado()*this.getLado();
        System.out.println("AREA: " +a+ " DEL CUADRADO DEL COLOR: " +this.getColor());
    }
    public void perimetro(){
        int p = 4*this.getLado();
        System.out.println("PERIMETRO: " +p+ " DEL CUADRADO DEL COLOR: " +this.getColor());
    }
}