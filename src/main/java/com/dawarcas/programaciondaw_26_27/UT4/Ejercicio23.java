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
public class Ejercicio23 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner sc = new Scanner (System.in);
        System.out.print("Introduce un numero: ");
        int num = sc.nextInt();
        boolean primo = true;
        
        for (int i=2; i<num; i++) // condición podría ser también i <= num-1
        {
            if (num % i == 0) {
                primo = false;
                System.out.println(num + " es divisible entre " + i);
                break;
            }
        }
        
        System.out.println(primo ? "Es primo" : "No es primo");
    }
    
}
