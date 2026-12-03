/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.dawarcas.programaciondaw_26_27.UT4;

/**
 *
 * @author josemanuel
 */

import java.util.Scanner;

public class Ejercicio11 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner sc = new Scanner (System.in);
        
        System.out.print("Introduzca la nota: ");
        double nota = sc.nextDouble();
        
        if (nota < 0 || nota > 10)
        {
            System.out.println("Nota no valida");
        } else {
            System.out.println(nota >= 5 ? "Aprobado con la calificacion: " + nota : "Suspenso con la calificacion: " + nota);
        }
        
    }
    
}
