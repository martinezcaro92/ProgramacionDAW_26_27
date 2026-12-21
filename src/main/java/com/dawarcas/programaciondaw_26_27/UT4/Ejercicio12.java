package com.dawarcas.programaciondaw_26_27.UT4;

import java.util.Scanner;

/**
 * UT4 · Programación estructurada en Java (RA3)
 * Bloque 1 · Estructuras condicionales
 * Ejercicio 1.2 · Calificación en texto (Básico · 15 min)
 *
 * ENUNCIADO
 *   Lee una nota y muestra su calificación:
 *     menor que 5  Insuficiente     [5, 6)  Suficiente     [6, 7)  Bien
 *     [7, 9)       Notable          [9, 10] Sobresaliente
 *   - Usa una única cadena de if / else if / else.
 *   - Guarda el texto en una variable y muéstralo una sola vez al final.
 *   Pista: si las condiciones van en orden, no necesitas escribir
 *   nota >= 6 && nota < 7.
 *
 * QUÉ SE PRACTICA
 *   La estructura alternativa múltiple: Java comprueba las condiciones de
 *   arriba abajo y ejecuta SOLO la primera que se cumple.
 *
 * EJEMPLO DE EJECUCIÓN
 *   Introduzca la nota: 6,5
 *   Bien
 *
 * @author José Manuel Martínez
 */
public class Ejercicio12 {

    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);

        System.out.print("Introduzca la nota: ");
        double nota = sc.nextDouble();
        // Variable donde se guarda el texto; se muestra una sola vez al final.
        String calificacion;

        // Primero se descarta la nota no válida (igual que en el ejercicio 1.1).
        if (nota < 0 || nota > 10)
        {
            calificacion = "Nota no valida";
        } else if (nota <5) {
            calificacion = "Insuficiente";
        } else if (nota <6) {
            // Si llegamos aquí, ya sabemos que nota >= 5: basta con comprobar < 6.
            calificacion = "Suficiente";
        } else if (nota <7) {
            calificacion = "Bien";
        } else if (nota <9) {
            calificacion = "Notable";
        } else {
            // Ninguna condición anterior se cumple: la nota está entre 9 y 10.
            calificacion = "Sobresaliente";
        }

        // Un único println para todos los casos.
        System.out.println(calificacion);
    }
}
