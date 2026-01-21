package Estructuras_Repetitivas;

import java.util.Scanner;
/**
 *
 * @author ABEL
 */
public class DoWhileBasico {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int opcion;
        do {
            System.out.println("----MENU----");
            System.out.println("1. Saludar");
            System.out.println("2. Mostrar fecha");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = tcl.nextInt();
            
            switch (opcion) {
                case 1:
                    System.out.println(" Holaaa ");
                    break;

                case 2:
                    System.out.println("Funcionalidad no implementada");
                    break;

                case 0:
                    System.out.println("Saliendo del programa ");
                    break;

                default:
                    System.out.println("Opcion invalida");
            }
            
        } while (opcion != 0);
    }
}

/**
 * RUN
 * ----MENU----
1. Saludar
2. Mostrar fecha
0. Salir
Seleccione una opcion: 2
Funcionalidad no implementada
----MENU----
1. Saludar
2. Mostrar fecha
0. Salir
Seleccione una opcion: 1
 Holaaa 
----MENU----
1. Saludar
2. Mostrar fecha
0. Salir
Seleccione una opcion: 1
 Holaaa 
----MENU----
1. Saludar
2. Mostrar fecha
0. Salir
Seleccione una opcion: 0
Saliendo del programa 
BUILD SUCCESSFUL (total time: 9 seconds)
 */