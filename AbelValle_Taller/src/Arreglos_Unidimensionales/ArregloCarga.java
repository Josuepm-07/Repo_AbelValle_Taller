package Arreglos_Unidimensionales;

import java.util.Scanner;
/**
 *
 * @author ABEL
 */
public class ArregloCarga {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int n;
        System.out.print("Ingrese la cantidad de elementos (1-50): ");
        n = tcl.nextInt();
        
        if (n < 1 || n > 50) {
            System.out.println("Cantidad fuera de rango");
        } else {

            int[] arreglo = new int[n];

            // Carga de valores en el arreglo
            for (int i = 0; i < n; i++) {
                System.out.print("Ingrese el valor " + (i + 1) + ": ");
                arreglo[i] = tcl.nextInt();
            }

            System.out.println("Carga completada");
        }
    }
}

/**
 * RUN
 * Ingrese la cantidad de elementos (1-50): 51
Cantidad fuera de rango
BUILD SUCCESSFUL (total time: 3 seconds)
 */