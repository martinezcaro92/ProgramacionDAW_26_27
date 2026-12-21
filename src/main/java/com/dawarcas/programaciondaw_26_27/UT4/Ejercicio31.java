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
public class Ejercicio31 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner (System.in);
        
        // Apartado a)
        System.out.print("Radio del circulo: ");
        double radio = sc.nextDouble();
        
        double area = Math.PI * Math.pow(radio, 2);
        double longitud = 2 * Math.PI * radio;
        
        System.out.printf("Area: %.2f%n", area);
        System.out.printf("Longitud: %.2f%n", longitud);
        
        //Apartado b)
        System.out.print("Cateto a: ");
        double catetoA = sc.nextDouble();
        
        System.out.print("Cateto b: ");
        double catetoB = sc.nextDouble();
        
        double hipotenusa = Math.sqrt(Math.pow(catetoA,2)+Math.pow(catetoB, 2));
        System.out.printf("Hipotenusa: %.2f%n",hipotenusa);
        
        //Apartado c)
        
        System.out.print("Superficie habitación (m2): ");
        double supHabitacion = sc.nextDouble();
        
        System.out.print("Superficie baldosa (m2): ");
        double supBaldosa = sc.nextDouble();
        
        int numBaldosas = (int) Math.ceil(supHabitacion/supBaldosa);
        System.out.println("Necesitas " + numBaldosas + " baldosas");
    }
    
}
