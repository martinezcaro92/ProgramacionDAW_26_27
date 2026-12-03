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

public class Ejercicio12 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner sc = new Scanner (System.in);
        
        System.out.print("Introduzca la nota: ");
        double nota = sc.nextDouble();
        String calificacion;
        
        
        if (nota < 0 || nota > 10)
        {
            calificacion = "Nota no valida";
        } else if (nota <5) {
            calificacion = "Insuficiente";
        } else if (nota <6) {
            calificacion = "Suficiente";
        } else if (nota <7) {
            calificacion = "Bien";
        } else if (nota <9) {
            calificacion = "Notable";
        } else {
            calificacion = "Sobresaliente";
        }
        
        System.out.println(calificacion);
    }
    
}
