package vector;

/**
 *
 * @author MARCOS
 */
public class vector {
    //atributos del vector
    private final int MAX;
    private int[] vec;
    //* constructor 1
    public vector(){
        this.MAX = 10;
        this.vec = new int [this.MAX];
    }
    //* constructor 2
    public vector (int max){
        this.MAX=max;
        this.vec=new int [this.MAX];
    }
    //no se recomienda get - set
    //metodo llenar datos1
    public void llenar(){
        for (int i = 0; i < this.MAX; i++) {
            this.vec[i]=(int)(Math.random()*80);
        }
    }
      //metodo llenar datos 2
//    public void llenar(int n){
//        for (int i = 0; i < this.MAX; i++) {
//            this.vec[i]=(int)(Math.random()*n);
//        }
//    }
    //metodo mostrar datos del vector
    public void mostrar (){
        System.out.println("\n datos del vector.......");
        for (int i = 0; i < this.MAX; i++) {
            System.out.print(this.vec[i]+ " - ");
        }
        System.out.println("");
    }
}
