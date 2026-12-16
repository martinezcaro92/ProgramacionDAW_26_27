package com.dawarcas.programaciondaw_26_27.UT4;

import java.util.Scanner;

/**
 * UT4 · Programación estructurada en Java (RA3)
 * Bloque 2 · Estructuras repetitivas
 * Ejemplo de clase · El bucle do-while para validar un dato
 *
 * OBJETIVO
 *   Ver cómo funciona un do-while: primero ejecuta el cuerpo y DESPUÉS
 *   comprueba la condición, así que el cuerpo se ejecuta siempre al menos
 *   una vez. Por eso es perfecto para validar datos: se pide un valor y se
 *   vuelve a pedir mientras sea incorrecto.
 *   Equivale al Repetir … Hasta Que de PSeInt (UT2), con una diferencia
 *   importante: PSeInt repite HASTA QUE la condición sea verdadera y Java
 *   repite MIENTRAS sea verdadera. Al traducir hay que negar la condición.
 *
 * EJEMPLO DE EJECUCIÓN
 *   Introduzca la nota: 12
 *   Introduzca la nota: -1
 *   Introduzca la nota: 8
 *   La nota introducida es: 8
 *
 * @author José Manuel Martínez
 */
public class BucleDoWhile {

    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        // Se declara fuera del bucle para poder usarla en la condición y al final.
        int nota;

        // El cuerpo se ejecuta al menos una vez: siempre se pide la nota.
        do {
            System.out.print("Introduzca la nota: ");
            nota = sc.nextInt();
        // Se repite MIENTRAS la nota NO sea válida. Ojo al punto y coma final.
        } while (nota<0 || nota >10);

        // Si llegamos aquí, la nota está entre 0 y 10.
        System.out.println("La nota introducida es: " + nota);
    }
}
