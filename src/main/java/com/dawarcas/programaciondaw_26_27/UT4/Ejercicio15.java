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
public class Ejercicio15 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner sc = new Scanner (System.in);
        
        System.out.print("El primer numero: ");
        double a = sc.nextDouble();
        System.out.print("Operador (+ - * / %): ");
        char op = sc.next().charAt(0);
        
        System.out.print("El segundo numero: ");
        double b = sc.nextDouble();
        
        // La variable donde se almacena el resultado se muestra fuera para 
        // poder imprimirla fuera del switch (printf)
        double resultado = 0;
        switch (op) {
            case '+':
                resultado = a + b;
                break;
            case '-':
                resultado = a - b;
                break;
            case '*', 'x':
                resultado = a * b;
                break;
            case '/':
                if (b == 0) {
                    System.out.println("Error: El divisor no puede ser 0");
                } else {
                    resultado = a / b;
                }
                break;
                
            case '%':
                if (b == 0) {
                    System.out.println("Error: El divisor no puede ser 0");
                } else {
                    resultado = a % b;
                }
                break;
            default:
                System.out.println("Operacion no contemplada");
                break;
        }
        System.out.printf("%.2f %c %.2f = %.2f%n", a, op, b, resultado);
        
    }
    
}
