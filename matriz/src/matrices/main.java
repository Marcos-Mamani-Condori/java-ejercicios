package matrices;
/**
 *
 * @author MARCOS RODRIGO MAMANI CONDORI
 */
public class main {
    public static void main(String[] args) {
        matriz m1 = new matriz();
        m1.llenar();
        m1.mostrar();
//        int fil = 3, col = 3, cont = 1;
//        int[][] mat = new int[fil + 1][col + 1];
//        //llenar matriz
//        for (int i = 1; i <= fil; i++) {
//            for (int j = 1; j <= col; j++) {
//              mat[i][j]=(int)(Math.random()*10);  
//            }
//        }
////          for (int i = 1; i <= fil; i++) {
////            for (int j = 1; j <= col; j++) {
////                mat[i][j]=(i-1)*col+j;
////        }}
////        for (int i = 1; i <= fil; i++) {
////            for (int j = 1; j <= col; j++) {
////                mat[i][j] = (i - 1) * col + j;
////            }
////        }
//
//        //mostrar una matriz
//        for (int i = 1; i <= fil; i++) {
//            for (int j = 1; j <= col; j++) {
//                System.out.print(mat[i][j] + "\t");
//            }
//            System.out.println("");
//        }
//        //suma de columna constante
//        int sumacol = 0;
//        for (int i = 1; i <= fil; i++) {
//            sumacol = sumacol + mat[i][3];
//        }
//        System.out.println("la suma es: " + sumacol);
//        //sumar fila constante
//        int sumafil = 0;
//        for (int j = 1; j <= col; j++) {
//            sumafil = sumafil + mat[2][j];
//        }
//        System.out.println("la suma es: " + sumafil);
//        //hallar mayor
//        int max = -1, f = -1, c = -1;
//
//        for (int i = 1; i <= fil; i++) {
//            for (int j = 1; j <= col; j++) {
//                if (max < mat[i][j]) {
//                    max = mat[i][j];
//                    f = i;
//                    c = j;
//                }
//            }
//        }
//        //hallar menor
//        int min = 999, fc = -1, cc = -1;
//
//        for (int i = 1; i <= fil; i++) {
//            for (int j = 1; j <= col; j++) {
//                if (min > mat[i][j]) {
//                    min = mat[i][j];
//                    fc = i;
//                    cc = j;
//                }
//            }
//        }
//        System.out.println("el min es: " + min + "\tEn: (fila " + fc + ", columna " + cc + ")");
//        System.out.println("el max es: " + max + "\tEn: (fila " + f + ", columna " + c + ")");
//        //sumar diagonal
////        int sumar=0,d=1,e=1;
////        for (int j = 1; j <= col; j++) {
////            sumar=sumar+mat[d][e];
////        d=d+1;
////                e=e+1;
////        }
//        int sumap = 0;
//        for (int i = 1; i <= fil; i++) {
//            for (int j = 1; j <= col; j++) {
//                if (mat[i] == mat[j]) {
//                    sumap = sumap + mat[i][j];
//                }
//            }
//        }
//        System.out.println("la suma diagonal principal es: " + sumap);
//
//        int sumar1 = 0, d1 = 1, e1 = col;
//        for (int j = 1; j <= col; j++) {
//            sumar1 = sumar1 + mat[d1][e1];
//            d1 = d1 + 1;
//            e1 = e1 - 1;
//        }
//        System.out.println("la suma diagonal secundaria es: " + sumar1);
    }

}
