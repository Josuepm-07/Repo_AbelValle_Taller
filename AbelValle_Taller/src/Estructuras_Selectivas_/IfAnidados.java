package Estructuras_Selectivas_;

import java.util.Scanner;
/**
 *
 * @author ABEL
 */
public class IfAnidados {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int puntaje;
        System.out.print("Ingrese el puntaje: ");
        puntaje = tcl.nextInt();
        if (puntaje < 0 || puntaje > 100){
            System.out.println("Puntaje Invalido");
        } else {
            if (puntaje >= 90){
                System.out.println("Excelente");
            } else {
                if (puntaje >= 70){
                    System.out.println("Bueno");
                } else {
                    System.out.println("En proceso");
                }
            }
        }
    }
}

/**
 * RUN
 * Ingrese el puntaje: 101
Puntaje Invalido
BUILD SUCCESSFUL (total time: 3 seconds)
 */
