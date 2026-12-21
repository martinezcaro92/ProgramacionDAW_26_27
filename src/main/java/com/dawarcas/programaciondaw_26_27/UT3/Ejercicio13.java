package com.dawarcas.programaciondaw_26_27.UT3;

/**
 * UT3 · Introducción a estructuras de datos (RA6)
 * Bloque 1 · Mi primer programa en Java
 * Ejercicio 1.3 · Del pseudocódigo a Java (Básico · NetBeans · Visto en clase)
 *
 * ENUNCIADO
 *   Pseudocódigo (UT2):
 *
 *     Algoritmo Presentacion
 *         // Muestra los datos del módulo
 *         Escribir "Módulo: Programación"
 *         Escribir "Ciclo: DAW"
 *         Escribir "Horas: ", 240
 *     FinAlgoritmo
 *
 *   1. Traduce el algoritmo a una clase Java llamada Presentacion.
 *   2. Añade un comentario de bloque al principio con el nombre y el objetivo
 *      del programa.
 *   3. Mantén el comentario // del algoritmo.
 *   4. Ejecuta y comprueba la salida.
 *
 * SOLUCIÓN
 *   Nombre del programa: Presentacion. Objetivo: mostrar los datos del módulo
 *   de Programación (apartado 2: este comentario cumple esa función).
 *   La traducción es casi línea a línea:
 *     Algoritmo ... FinAlgoritmo  →  la clase y su método main
 *     Escribir                    →  System.out.println
 *     la coma que separa datos    →  el operador +
 *   Hay otra versión de este ejercicio, hecha en clase, en Presentacion.java.
 *
 * SALIDA ESPERADA
 *   Módulo: Programación
 *   Ciclo: DAW
 *   Horas: 240
 *
 * @author José Manuel Martínez
 */
public class Ejercicio13 {

    public static void main(String[] args) {
        // Apartado 3: se mantiene el comentario del algoritmo.
        // Muestra los datos del módulo
        System.out.println("Módulo: Programación");
        System.out.println("Ciclo: DAW");
        // En PSeInt se escribía "Horas: ", 240. En Java el + une el texto y el número.
        System.out.println("Horas: " + 240);
    }
}
