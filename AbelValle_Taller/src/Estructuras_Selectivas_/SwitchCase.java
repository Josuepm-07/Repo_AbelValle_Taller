package Estructuras_Selectivas_;

import java.util.Scanner;
/**
 *
 * @author ABEL
 */
public class SwitchCase {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int opcion;
        int num1;
        int num2;
        
        System.out.println("-----MENU DE OPCIONES-----");
        System.out.println("1= +");
        System.out.println("2= -");
        System.out.println("3= *");
        System.out.println("4= /");
        System.out.print("Seleccione una opcion: ");  
        opcion = tcl.nextInt();
        
        System.out.print("Ingrese valor del numero 1: ");
        num1 = tcl.nextInt();
        System.out.print("Inggrese el valor del numero 2: ");
        num2 = tcl.nextInt();
        
        switch (opcion) {
            case 1: 
                System.out.println("Resultado: " + (num1 + num2));
                break;
                
            case 2:
                System.out.println("Resultado: " + (num1 - num2));
                break;
                
            case 3:
                System.out.println("Resultado: " + (num1 * num2));
                break;
                
            case 4:
                if (num2 == 0){
                    System.out.println("No se puede dividir para 0");
                } else {
                    System.out.println("Resultado: " + (num1 / num2));
                }                    
                break;    
                
            default:
                System.out.println("Opcion invalida");
        }
    }
}

/**
 * RUN
 * -----MENU DE OPCIONES-----
1= +
2= -
3= *
4= /
Seleccione una opcion: 1
Ingrese valor del numero 1: 5
Inggrese el valor del numero 2: 0
Resultado: 5
BUILD SUCCESSFUL (total time: 13 seconds)
 */