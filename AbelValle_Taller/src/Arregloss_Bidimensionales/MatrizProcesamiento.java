package Arregloss_Bidimensionales;

import java.util.Scanner;
/**
 *
 * @author ABEL
 */
public class MatrizProcesamiento {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int n;
        int m;
        int sumaTotal, sumaDiagonal;
        System.out.println("Ingrese el numero de filas: ");
        n = tcl.nextInt();
        System.out.println("Ingrese el numero d columnas: ");
        m = tcl.nextInt();
        
        int[][] matriz = new int[n][m];

        // Carga de la matriz
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print("Ingrese el valor [" + i + "][" + j + "]: ");
                matriz[i][j] = tcl.nextInt();
            }
        }

        sumaTotal = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                sumaTotal += matriz[i][j];
            }
        }

        System.out.println("Suma total de elementos: " + sumaTotal);

        if (n == m) {
            sumaDiagonal = 0;
            for (int i = 0; i < n; i++) {
                sumaDiagonal += matriz[i][i];
            }
            System.out.println("Suma de la diagonal principal: " + sumaDiagonal);
        } else {
            System.out.println("Diagonal no aplica");
        }

    }
}
