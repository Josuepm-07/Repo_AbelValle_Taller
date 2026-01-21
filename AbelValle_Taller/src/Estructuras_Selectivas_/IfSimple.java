package Estructuras_Selectivas_;

import java.util.Scanner;
/**
 *
 * @author ABEL
 */
public class IfSimple {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        
        System.out.print("ingrese su edad: ");
        int edad = tcl.nextInt();
        
        if (edad >= 18) {
            System.out.println("edad permitida ");       
        }      
        if (edad < 0) {
            System.out.println("Edad invalida ");
        }
    }
}

/**
 * Run
 * ingrese su edad: 18
 * edad permitida 
 * BUILD SUCCESSFUL (total time: 2 seconds) 
 */