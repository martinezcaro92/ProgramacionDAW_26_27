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
public class Ejercicio13 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce un anio: ");
        int anio = sc.nextInt();
        
        boolean bisiesto = ((anio%4 == 0 && anio%100 != 0) || (anio%400==0));
        
        if (bisiesto)
        {
            // Entra en esta parte del if si la variable bisiesto toma
            // el valor true
            System.out.println("El anio " + anio + " SI es bisiesto");
        } else {
            // Entra en esta parte del if si la variable bisiesto toma
            // el valor false
            System.out.println("El anio " + anio + " NO es bisiesto");
        }
    }
    
}
