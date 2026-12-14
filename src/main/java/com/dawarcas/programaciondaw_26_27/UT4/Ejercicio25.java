/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.dawarcas.programaciondaw_26_27.UT4;

import java.util.Scanner;
import java.util.Random;

/**
 *
 * @author josemanuel
 */
public class Ejercicio25 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner sc = new Scanner(System.in);
        int numeroAleatorio = new Random().nextInt(1, 101);
        
        System.out.println("He pensado un número del 1 al 100");
        System.out.println("Tienes 7 intentos.");
        
        int contador = 0;
        int num;
        boolean acertado = false;
        
        do {
            contador++;
            System.out.print("Intento " + contador + ": ");
            num = sc.nextInt();
            
            if (num == numeroAleatorio)
            {
                acertado = true;
            } else if (num < numeroAleatorio) {
                System.out.println("El numero que buscas es MAYOR");
            } else {
                System.out.println("El numero que buscas es MENOR");
            }  
        } while (contador <= 7 && num != numeroAleatorio);
        
        if (num == numeroAleatorio) {
            System.out.println("Correcto. Lo has adivinado en " + contador + " intentos");
        } else {
            System.out.println("No has adivinado el numero. El numero era: " + numeroAleatorio);
        }
        
        
        
        
    }
    
}
