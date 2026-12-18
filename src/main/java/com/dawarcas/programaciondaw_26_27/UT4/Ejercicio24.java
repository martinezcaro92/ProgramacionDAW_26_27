/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.dawarcas.programaciondaw_26_27.UT4;

import java.util.Scanner;

/**
 *
 * @author josemanuel
 */
public class Ejercicio24 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        System.out.print("Altura: ");
        int h = sc.nextInt();

        System.out.println("a) Cuadrado");
        for (int fila = 1; fila <= h; fila++) {
            for (int col = 1; col <= h; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        System.out.println("b) Triángulo");
        for (int fila = 1; fila <= h; fila++) {
            for (int col = 1; col <= fila; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        System.out.println("c) Triángulo invertido");
        for (int fila = h; fila >= 1; fila--) {
            for (int col = 1; col <= fila; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        System.out.println("d) Pirámide");
        for (int fila = 1; fila <= h; fila++) {
            for (int esp = 1; esp <= h - fila; esp++) {
                System.out.print(" ");
            }
            for (int col = 1; col <= 2 * fila - 1; col++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
}
