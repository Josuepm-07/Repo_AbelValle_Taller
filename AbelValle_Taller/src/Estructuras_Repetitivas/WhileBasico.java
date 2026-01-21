package Estructuras_Repetitivas;

import java.util.Scanner;
/**
 *
 * @author ABEL
 */
public class WhileBasico {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        String ContraCorrecta = "utpl";
        String NIntentos = "";
        int contador = 0;
        while (!NIntentos.equals(ContraCorrecta)) {
            System.out.print("Ingrese la conrrasena: ");
            NIntentos = tcl.next();
            contador++;
        }
        System.out.println("Acceso permitido en " + contador + " intentos");
    }
}


/**
 * Run 
 * 
 *Ingrese la conrrasena: UTPL
 *Ingrese la conrrasena: utpl
 *Acceso permitido en 2 intentos
 *BUILD SUCCESSFUL (total time: 6 seconds)
 */