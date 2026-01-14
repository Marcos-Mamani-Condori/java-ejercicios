package herencia;
public class circulo1 extends figura_geometrica {
    //sin atributos
    //constructor 1
    public circulo1(){
        super();
    }

    public circulo1(int lado, String color) {
        super(lado, color);
    }
    //metodos 
    public void area (){
        double a = Math.PI*Math.pow(this.getLado(), 2);
        System.out.println("EL AREA ES: " +a+ " DEL CIRCULO DEL COLOR: " +this.getColor() );
    }
    public void perimetro(){
        double p = 2*Math.PI*this.getLado();
        System.out.println("EL PERIMETRO ES: " +p+ " DEL CIRCULO DEL COLOR: " +this.getColor() );
    }
}
