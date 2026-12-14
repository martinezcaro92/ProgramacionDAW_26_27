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
public class Ejercicio21 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner (System.in);
        int opcion;
        
        do {
            System.out.print("Numero(1-10): ");
            opcion = sc.nextInt();
        } while (opcion < 1 || opcion > 10);
        
        for (int i = 1; i<=10; i++){
            System.out.printf("%2d x %2d = %3d%n", opcion, i, (opcion*i));
        }
        
    }
    
}
