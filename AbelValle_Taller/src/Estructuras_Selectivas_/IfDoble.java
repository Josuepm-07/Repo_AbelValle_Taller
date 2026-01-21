package Estructuras_Selectivas_;

import java.util.Scanner;
/**
 *
 * @author ABEL
 */
public class IfDoble {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int notaF;
        System.out.print("Ingrese la nota final: ");
        notaF = tcl.nextInt();
        if (notaF < 0 || notaF > 100) {
            System.out.println("Nota invalida");
        } 
        else {
            if (notaF >= 70) {
                System.out.println("Aprobado");
            } else {
                System.out.println("Reprobado");
            }
        }    
    }
}

/**
 * RUN
 * Ingrese la nota final: 120
 * Nota invalida
 * BUILD SUCCESSFUL (total time: 2 seconds)
 */