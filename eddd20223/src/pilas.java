
import java.util.Scanner;
import java.util.Stack;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
/**
 *
 * @author MARCOS
 */
public class pilas {

    public static void main(String[] args) {
        //ingresar datos numericos como cadenas
        Stack<Integer> pila = new Stack<Integer>();
//        pila.add((int)(Math.random()*10));
//        pila.push((int)(Math.random()*20));
//        pila.push(6);
//        System.out.println(pila);
//        Stack <String> pilas= new Stack <String> ();
//        pilas.add("hola");
//        pilas.push("marta");
//        pilas.push("lola");
//        System.out.println(pilas);
//        //sacar un dato
//        pila.pop();
//        System.out.println(pila);
//        pilas.pop();
//        System.out.println(pilas);
//        //muestra quien esta arriba
//        pila.peek();
//        System.out.println("sds" +pila.peek());

//metodos a usarrr
//     invertirnumero();
//        separarnumeros(7897987);
        System.out.println("Ingrese primera Cadena");
      Scanner entrada= new Scanner (System.in);
      int cod=0;
      String letras =entrada.nextLine(),jhos;
       do {            
            if (letras.length()<7){
            System.out.println("error usted escribio menos de 7 digitos ingrese de nuevo");
            letras =entrada.next();
            cod =1;
        }
            if (letras.length()>7){
                System.out.println("error usted escribio mas de 7 digitos ingrese de nuevo");
            letras =entrada.next();
            cod =1;
            }
            if (letras.length()==7){
                        System.out.println("CORRECTO");
                        cod=0;
            }
            
        } while (cod==1);
       System.out.println("Ingrese segunda Cadena");
      String cinco =entrada.nextLine();
       do {            
            if (cinco.length()<5){
            System.out.println("error usted escribio menos de 5 digitos ingrese de nuevo");
            cinco =entrada.next();
            cod =1;
        }
            if (cinco.length()>5){  
                System.out.println("error usted escribio mas de 5 digitos ingrese de nuevo");
            cinco =entrada.next();
            cod =1;
            }
                if (cinco.length()==5){

                System.out.println("CORRECTO");
                        cod=0;
            }
                        
            
        } while (cod==1);
Stack <String> separados = new Stack<String>();
separados=separarletras(letras,cinco);
        
    }

    public static void invertirnumero() {
        String invertir;
        Scanner entrada = new Scanner(System.in);
        int resto, invertido = 0, to = 1, numero = 123456789;
        System.out.println("escriba un numero a invertir: ");
        invertir = entrada.next();

        int number = Integer.parseInt(invertir);

        while (number > 0) {
            resto = number % 10;
            invertido = invertido * 10 + resto;
            number /= 10;

        }
        System.out.println("el numero invertido es: ");
        System.out.println(invertido);
    }

    public static void separarnumeros(int num) {
        Stack<Integer> nn = new Stack<Integer>();
        Stack<Integer> nns = new Stack<Integer>();
        while (num != 0) {
            int m, inversor = 0;
            m = num % 10;
            inversor = inversor * 10 + m;
            num = num / 10;
            nn.push(inversor);
        }
        int tamaño = nn.size();
        for (int i = 0; i < tamaño; i++) {

            nns.add(nn.pop());
        }
        System.out.println("pila: " + nns);

    }

    public static Stack separarletras(String palabra1, String palabra2) {
        Scanner entrada = new Scanner(System.in);
       
        Stack<String> nn = new Stack<String>();
        Stack<String> nnf = new Stack<String>();
        Stack<String> nns = new Stack<String>();
        Stack<String> nncopia = new Stack<String>();
        int tamañom = 0, tamaño = palabra1.length(), tamaño2 = palabra2.length();
        for (int i = tamaño; i > 0; i--) {
            char c = palabra1.charAt(i - 1);
            nn.push(c + "");
        }
        for (int i = tamaño2; i > 0; i--) {
            char c = palabra2.charAt(i - 1);
            nns.push(c + "");
            if (tamaño < tamaño2) {
                tamañom = tamaño;
            } else {
                tamañom = tamaño2;
            }
        }
        int tamaño3 = tamaño + tamaño2;
        int señalador = 0;
        String prim = "";
        for (int i = 1; i < tamaño3 + 1; i++) {

            switch (señalador) {
                case 0: {
                    prim = nn.pop();
                    nnf.add(prim);
                    nncopia.add(prim);
                    break;
                }
                case 1: {
                    prim = nns.pop();
                    nnf.add(prim);
                    nncopia.add(prim);
                    break;
                }
                case 3: {
                    System.out.println("");
                    break;
                }
            }

            if (tamañom + tamañom <= i) {

                señalador = 3;
                int t = (tamaño - tamaño2);
                if (t < 0) {
                    t = t * -1;
                }
                for (int j = 0; j < t; j++) {
                    if (!nn.isEmpty()) {
                        prim = nn.pop();
                        nnf.add(prim);
                        nncopia.add(prim);
                    }
                    if (!nns.isEmpty()) {
                        prim = nns.pop();
                        nnf.add(prim);
                        nncopia.add(prim);
                    }
                }
            }
            if (señalador == 0) {
                señalador = 1;
            } else if (señalador == 1) {
                señalador = 0;
            }

        }
        System.out.println("ambas palabras fusionadas: " + "(" + palabra1 + ")" + "+" + "(" + palabra2 + ")");
        Stack<String> nnas = new Stack<String>();
        Stack<String> nnfinal = new Stack<String>();
        Stack<Integer> nncodigoasc = new Stack<Integer>();
        System.out.println("\t " + nnf);
        //invertimos la pila para la conversion a codigo ascii
        for (int i = 0; i < tamaño3; i++) {
            String numero=nnf.pop();
            nnas.add(numero);
            nnfinal.add(numero);
        }

        // covertir en codigo ascci todo lo fusionado
         Stack<Integer> auxiliar = new Stack<Integer>();
         Stack<Integer> codigoascii = new Stack<Integer>();
        System.out.print("\t");
        for (int i = 1; i < tamaño3 + 1; i++) {
            String caracter = nnas.pop();
           
           
            char ca = caracter.charAt(0);

            int c = ca;
            auxiliar.push(c);
            codigoascii.push(c);
            System.out.print("" + c + ",");
        }
        System.out.println("");
        //convertimos a binarios
         Stack<Integer> auxiliar2 = new Stack<Integer>();
    int tamaño4=nncopia.size();
    for (int i = 1; i < tamaño4 + 1; i++) {
     auxiliar2.add(auxiliar.pop());
       nncodigoasc.add(codigoascii.pop());
     
    }
        System.out.println("");
        System.out.println("\t CONVERSION DE TODO");
        
           System.out.println("letras   |    "+"ASCII    |   "+"BINARIOS");
           System.out.println("--------------------------------------------");
       for (int i = 1; i < tamaño4 + 1; i++) {
       
        int numero=auxiliar2.pop();
        String binary = Integer.toBinaryString(numero);
        System.out.println(nnfinal.pop()+"             "+nncodigoasc.pop()+"       " +" "+binary);
           System.out.println("---------------------------------------------");
    } 
        return nncopia;
    }

}
