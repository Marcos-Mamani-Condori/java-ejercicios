package matrices;

/**
 *
 * @author MARCOS
 */
public class matriz {

    // atributos de la matriz
    private final int fil;
    private final int col;
    private String[][] mat;

    //* constructor 1
    public matriz() {
        this.fil = 6;
        this.col = 5;
        this.mat = new String[this.fil + 1][this.col + 1];
    }

    //* constructor 2
    public matriz(int fil, int col) {
        this.fil = fil;
        this.col = col;
        this.mat = new String[this.fil + 1][this.col + 1];
    }

    //metodo llenar 
    public void llenar(String datos) {
        for (int i = 1; i <= this.fil; i++) {
            for (int j = 1; j <= this.col; j++) {
                this.mat[i][j] = datos;
            }

        }
    }

    //*metodo mostrar
    public void mostrar() {
        System.out.println("\n datos de la matriz");
        for (int i = 1; i < this.fil; i++) {
            for (int j = 1; j < this.col; j++) {
                System.out.print(" " + mat[i][j] + "\t");
            }
            System.out.println("");
        }
        System.out.println("");
    }
}
