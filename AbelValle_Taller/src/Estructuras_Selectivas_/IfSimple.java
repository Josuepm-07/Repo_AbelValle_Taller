package Estructuras_Selectivas_;

import java.util.Scanner;
/**
 *
 * @author ABEL
 */
public class IfSimple {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        
        System.out.println("ingrese su edad: ");
        int edad = tcl.nextInt();
        
        if (edad >= 18) {
            System.out.println("edad permitida ");       
        }      
        if (edad <= 0) {
            System.out.println("Edad invalida ");
        }
    }
}
