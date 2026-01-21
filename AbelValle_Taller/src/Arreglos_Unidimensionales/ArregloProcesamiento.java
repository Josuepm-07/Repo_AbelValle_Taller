package Arreglos_Unidimensionales;

import java.util.Scanner;
/**
 *
 * @author ABEL
 */
public class ArregloProcesamiento {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int n;
        int mayor, menor;
        int suma;
        double promedio;
        
        System.out.print("Ingrese la cantidad de elementos (1-50): ");
        n = tcl.nextInt();
        
        if (n < 1 || n > 50) {
            System.out.println("Cantidad fuera de rango");
        } else {

            int[] arreglo = new int[n];

            // Carga del arreglo
            for (int i = 0; i < n; i++) {
                System.out.print("Ingrese el valor " + (i + 1) + ": ");
                arreglo[i] = tcl.nextInt();
            }
            mayor = arreglo[0];
            menor = arreglo[0];
            suma = 0;
            for (int i = 0; i < n; i++) {
                if (arreglo[i] > mayor) {
                    mayor = arreglo[i];
                }

                if (arreglo[i] < menor) {
                    menor = arreglo[i];
                }

                suma += arreglo[i];
            }
            promedio = suma / n;
            System.out.println("Mayor: " + mayor);
            System.out.println("Menor: " + menor);
            System.out.printf("Promedio: %.2f%n", promedio);
        }
    }
}

/**
 * RUN
 * Ingrese la cantidad de elementos (1-50): 10
Ingrese el valor 1: 2
Ingrese el valor 2: 3
Ingrese el valor 3: 5
Ingrese el valor 4: 4
Ingrese el valor 5: 6
Ingrese el valor 6: 87
Ingrese el valor 7: 4
Ingrese el valor 8: 2
Ingrese el valor 9: 12
Ingrese el valor 10: 43
Mayor: 87
Menor: 2
Promedio: 16,00
BUILD SUCCESSFUL (total time: 14 seconds)
 */