package Arreglos_Unidimensionales;

import java.util.Scanner;
/**
 *
 * @author ABEL
 */
public class ArreglosRecorrido {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int n;
        int pares;
        int impares;
        System.out.print("Ingrese la cantidad de elementos: ");
        n = tcl.nextInt();
        
        int [] arreglo = new int [n];
        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese el valor " + (i + 1) + ": ");
            arreglo[i] = tcl.nextInt();
        }

        pares = 0;
        impares = 0;
        
        System.out.print("Valores ingresados: ");
        for (int i = 0; i < n; i++) {
            System.out.print(arreglo[i] + ",");

            if (arreglo[i] % 2 == 0) {
                pares++;
            } else {
                impares++;
            }
        }

        System.out.println("\nPares: " + pares + "  Impares: " + impares);
    }
}

/**
 * RUN
 * Ingrese la cantidad de elementos: 5
Ingrese el valor 1: 1
Ingrese el valor 2: 2
Ingrese el valor 3: 3
Ingrese el valor 4: 4
Ingrese el valor 5: 5
Valores ingresados: 1,2,3,4,5
Pares: 2  Impares: 3
BUILD SUCCESSFUL (total time: 11 seconds)
 */