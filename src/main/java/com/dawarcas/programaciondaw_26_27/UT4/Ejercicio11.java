package com.dawarcas.programaciondaw_26_27.UT4;

import java.util.Scanner;

/**
 * UT4 · Programación estructurada en Java (RA3)
 * Bloque 1 · Estructuras condicionales
 * Ejercicio 1.1 · ¿Aprobado? (Básico · 10 min)
 *
 * ENUNCIADO
 *   - Lee una nota decimal con Scanner.
 *   - Si no está entre 0 y 10, muestra «Nota no válida».
 *   - Si no, indica si es Aprobado o Suspenso junto con la nota.
 *   - Prueba con 7,5 · 4 · 5 · 10 · −2 · 11.
 *   Pista: primero descarta los valores no válidos con || y después usa else if.
 *
 * QUÉ SE PRACTICA
 *   - Leer datos del teclado con Scanner.
 *   - Validar un dato antes de usarlo, con el operador lógico || (O).
 *   - El operador ternario: condición ? valorSiTrue : valorSiFalse.
 *
 * EJEMPLO DE EJECUCIÓN
 *   Introduzca la nota: 7,5
 *   Aprobado con la calificacion: 7.5
 *   (con el sistema en español, la nota se escribe con coma: 7,5)
 *
 * @author José Manuel Martínez
 */
public class Ejercicio11 {

    public static void main(String[] args) {
        // Scanner lee lo que el usuario escribe en la consola (System.in).
        Scanner sc = new Scanner (System.in);

        System.out.print("Introduzca la nota: ");
        double nota = sc.nextDouble();

        // PASO 1 · Validar: la nota es incorrecta si es menor que 0 O mayor que 10.
        // Basta con que se cumpla una de las dos condiciones (||).
        if (nota < 0 || nota > 10)
        {
            System.out.println("Nota no valida");
        } else {
            // PASO 2 · Aquí ya sabemos que la nota es válida.
            // Operador ternario: si nota >= 5 se muestra el primer texto y, si no,
            // el segundo. Equivale a un if / else en una sola línea.
            System.out.println(nota >= 5 ? "Aprobado con la calificacion: " + nota : "Suspenso con la calificacion: " + nota);
        }
    }
}
