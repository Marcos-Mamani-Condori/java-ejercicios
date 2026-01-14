package herencia;
public class rectangulo1 extends figura_geometrica{
    private int altura;
    //constructor 1 
    public rectangulo1 (){
        super();  //agarrando el color y lado de la clase padre
        this.altura=0;
    }
    //constructor 2
    public rectangulo1(int base, int altura, String color){
        super(base, color);
        this.altura=altura;
    }
    //metodos
    public void area(){
        int a= this.getLado()*this.getAltura();
        System.out.println("AREA: " +a+ "DEL RECTANGULO DEL COLOR: " +this.getColor());
    }
    public void perimetros(){
        int a= 2*this.getLado()+2*this.getAltura();
        System.out.println("PERIMETRO: " +a+ "DEL RECTANGULO DEL COLOR: " +this.getColor());
    }
    //get- set
    public int getAltura() {
        return altura;
    }

    public void setAltura(int altura) {
        this.altura = altura;
    }
    
}
