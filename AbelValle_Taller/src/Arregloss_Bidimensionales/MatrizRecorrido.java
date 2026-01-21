package Arregloss_Bidimensionales;

import java.util.Scanner;

/**
 *
 * @author ABEL
 */
public class MatrizRecorrido {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int n;
        int m;
        
        System.out.print("Ingrese el numero de filas: ");
        n = tcl.nextInt();
        System.out.print("Ingrese el numero de columnas: ");
        m = tcl.nextInt();
        
        int[][] matriz = new int[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print("Ingrese el valor [" + i + "][" + j + "]: ");
                matriz[i][j] = tcl.nextInt();
            }
        }

        System.out.println("\nMatriz:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }

        // Calcular y mostrar suma por fila
        for (int i = 0; i < n; i++) {
            int sumaFila = 0;
            for (int j = 0; j <m; j++) {
                sumaFila += matriz[i][j];
            }
            System.out.println("Fila " + (i + 1) + " -> suma = " + sumaFila);
        }
    }
}

/**
 * RUN
 * Ingrese el numero de filas: 3
Ingrese el numero de columnas: 3
Ingrese el valor [0][0]: 1
Ingrese el valor [0][1]: 2
Ingrese el valor [0][2]: 3
Ingrese el valor [1][0]: 4
Ingrese el valor [1][1]: 5
Ingrese el valor [1][2]: 6
Ingrese el valor [2][0]: 1
Ingrese el valor [2][1]: 2
Ingrese el valor [2][2]: 3

Matriz:
1	2	3	
4	5	6	
1	2	3	
Fila 1 -> suma = 6
Fila 2 -> suma = 15
Fila 3 -> suma = 6
BUILD SUCCESSFUL (total time: 12 seconds)
 */