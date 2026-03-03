/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tareasemana.pkg12;

import java.util.InputMismatchException;
import java.util.Scanner;

public class TareaSemana12 {

    public static void main(String[] args) {

        int filas = 3;
        int columnas = 4;
        int[][] asientos = new int[filas][columnas];

        try (Scanner sc = new Scanner(System.in)) {
            int f = -1;
            int c = -1;

            while (true) {
                System.out.print("Ingrese fila (0 a " + (filas - 1) + "): ");
                try {
                    f = sc.nextInt();
                    if (f >= 0 && f < filas) {
                        break;
                    } else {
                        System.out.println(" Valor fuera de rango");
                    }
                } catch (InputMismatchException e) {
                    System.out.println(" Entrada no válida");
                    sc.next(); 
                }
            }

           
            while (true) {
                System.out.print("Ingrese columna (0 a " + (columnas - 1) + "): ");
                try {
                    c = sc.nextInt();
                    if (c >= 0 && c < columnas) {
                        break;
                    } else {
                        System.out.println("Valor fuera de rango");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Entrada no válida");
                    sc.next(); 
                }
            }

         
            if (asientos[f][c] == 0) {
                asientos[f][c] = 1; 
                System.out.println("Asiento (" + f + "," + c + ") marcado como ocupado.");
            } else {
                System.out.println(" El asiento (" + f + "," + c + ") ya estaba ocupado.");
            }

       
            System.out.println("\nEstado de la sala (0=Libre, 1=Ocupado):");
            imprimirMatriz(asientos);
        }
    }

    
    private static void imprimirMatriz(int[][] m) {
       
        System.out.print("    ");
        for (int j = 0; j < m[0].length; j++) {
            System.out.print("C" + j + " ");
        }
        System.out.println();

     
        for (int i = 0; i < m.length; i++) {
            System.out.print("F" + i + "  ");
            for (int j = 0; j < m[i].length; j++) {
                System.out.print(m[i][j] + "  ");
            }
            System.out.println();
        }

    }

}
