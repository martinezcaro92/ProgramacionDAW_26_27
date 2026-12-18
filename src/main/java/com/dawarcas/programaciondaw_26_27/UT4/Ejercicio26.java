/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.dawarcas.programaciondaw_26_27.UT4;

/**
 *
 * @author josemanuel
 */
public class Ejercicio26 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        int[] notas = {6, 8, 5, 9, 6};
        int suma = 0;
        int aprobados = 0;

        for (int i = 0; i < notas.length; i++) {
        //for (int i = 1; i <= notas.length; i++) { // Versión mal del ejercicio
            suma += notas[i];
            if (notas[i] >= 5) { // añadimos el = (quedando >= 5) porque el 5 también es aprobado
                aprobados++;
            }
        }
        double media = (double) suma / notas.length;

        System.out.println("Suma: " + suma);
        System.out.println("Media: " + media);
        System.out.println("Aprobados: " + aprobados);

    }
    
}
