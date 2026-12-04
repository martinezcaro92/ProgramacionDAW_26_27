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
public class Ejercicio14 {

    /**
     * @param args the command line arguments
     */
    enum Mes {ENERO, FEBRERO, MARZO, ABRIL, MAYO, JUNIO, JULIO, AGOSTO,
                SEPTIEMBRE, OCTUBRE, NOVIEMBRE, DICIEMBRE}
    
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        System.out.print ("Introduce el número de mes (1-12): ");
        int numero = sc.nextInt();
        
        System.out.print ("Introduce el año: ");
        int anio = sc.nextInt();
        
        if (numero >= 1 && numero <= 12){ // if (numero < 1 || numero > 12)
            Mes mesElegido = Mes.values()[numero - 1];

            int dias = 0;
            System.out.println("El mes elegido es: " + mesElegido + " del año: " + anio);

            switch (mesElegido) {
                case ENERO, MARZO, MAYO, JULIO, AGOSTO, OCTUBRE, DICIEMBRE:
                    dias = 31;
                    break;
                case ABRIL, JUNIO, SEPTIEMBRE, NOVIEMBRE:
                    dias = 30;
                    break;
                case FEBRERO:
                    dias = ((anio % 4 == 0 && anio % 100 != 0) || (anio % 400 == 0)) ? 29 : 28;
                    break;
                default:
                    System.out.println("Error: mes no contemplado");
                    break;
            }

            System.out.println("Los días del " + mesElegido + " son: " + dias);
        } else {
            System.out.println("El numero de mes introducido es inválido");
        }
        
        
    }
    
}
