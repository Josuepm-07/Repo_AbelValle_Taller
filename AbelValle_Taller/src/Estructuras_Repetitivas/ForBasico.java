package Estructuras_Repetitivas;

import java.util.Scanner;
/**
 *
 * @author ABEL
 */
public class ForBasico {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int n;
        System.out.print("Ingrese un numero entero: ");
        n = tcl.nextInt();
        
        if (n <= 0) {
            System.out.println("El número debe ser positivo");
        } else {
            for (int i = 1; i <= 12; i++) {
                System.out.println(n + " x " + i + " = " + (n * i));
            }
        }
    }
}

/**
 * RUN
 * Ingrese un numero entero: 5
5 x 1 = 5
5 x 2 = 10
5 x 3 = 15
5 x 4 = 20
5 x 5 = 25
5 x 6 = 30
5 x 7 = 35
5 x 8 = 40
5 x 9 = 45
5 x 10 = 50
5 x 11 = 55
5 x 12 = 60
BUILD SUCCESSFUL (total time: 1 second)
 */