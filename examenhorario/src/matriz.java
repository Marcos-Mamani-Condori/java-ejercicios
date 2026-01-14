

/**
 *
 * @author MARCOS
 */
public class matriz {

    // atributos de la matriz
    private int limite=5;
    private int concol=0;
    private int confil=0;
    private final int fil;
    private final int col;
    private String[][] mat;

    //* constructor 1
    public matriz() {
        this.fil = 2;
        this.col = 3;
        this.mat = new String[this.fil + 1][this.col + 1];
    }

    //* constructor 2
    public matriz(int fil, int col) {
        this.fil = fil;
        this.col = col;
        this.mat = new String[this.fil ][this.col ];
    }

    //metodo llenar 
    public String[][] matrizllenar(String datos) {
        int j,i,o=0;
         j=this.getConcol();
        i=this.getConfil();
        if(o==0){
        this.mat[i][j]=datos;}
//        System.out.println("la i "+ i+" la j "+j);
        if(this.getConfil()==this.getlimite()){
            i=0;
            this.setConfil(i);
            j=j+1;
            o=1;
            this.setConcol(j);
        }else{
            o=0;
        i=i+1;
        this.setConfil(i);}
        return this.mat;
    }

    //*metodo mostrar
    public void mostrar() {
        System.out.println("\n datos de la matriz");
        for (int i = 0; i < this.fil; i++) {
            for (int j = 0; j < this.col; j++) {
                System.out.print(" " + mat[i][j] + "\t");
            }
            System.out.println("");
        }

        System.out.println("");
    }
    public String[][] cargarmat  (){
        return this.getMat();
    }

    public int getConfil() {
        return confil;
    }

    public void setConfil(int confil) {
        this.confil = confil;
    }

    public int getConcol() {
        return concol;
    }

    public void setConcol(int concol) {
        this.concol = concol;
    }

    public int getlimite() {
        return limite;
    }

    public void setlimite(int con2) {
        this.limite = limite;
    }

    public String[][] getMat() {
        return mat;
    }

    public void setMat(String[][] mat) {
        this.mat = mat;
    }
}
