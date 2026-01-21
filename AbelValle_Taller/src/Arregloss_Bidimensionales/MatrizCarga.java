package Arregloss_Bidimensionales;

import java.util.Scanner;
/**
 *
 * @author ABEL
 */
public class MatrizCarga {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int n;
        int m;
        
        System.out.println("Ingrese el numero de filas: ");
        n = tcl.nextInt();
        System.out.println("Ingrese el numero de columnas: ");
        m = tcl.nextInt();
        
        if (n < 1 || n > 10 || m < 1 || m > 10) {
            System.out.println("Dimensiones fuera de rango");
        } else {

            int[][] matriz = new int[n][m];

            // Carga de la matriz
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    System.out.print("Ingrese el valor [" + i + "][" + j + "]: ");
                    matriz[i][j] = tcl.nextInt();
                }
            }

            System.out.println("\nMatriz cargada");
        }
    }
}

/**
 * RUN
 * Ingrese el numero de filas: 
2
Ingrese el numero de columnas: 
3
Ingrese el valor [0][0]: 1
Ingrese el valor [0][1]: 2
Ingrese el valor [0][2]: 3
Ingrese el valor [1][0]: 4
Ingrese el valor [1][1]: 5
Ingrese el valor [1][2]: 6

Matriz cargada
BUILD SUCCESSFUL (total time: 8 seconds)
 */