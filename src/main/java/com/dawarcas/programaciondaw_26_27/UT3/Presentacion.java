package com.dawarcas.programaciondaw_26_27.UT3;

/**
 * UT3 · Introducción a estructuras de datos (RA6)
 * Bloque 1 · Mi primer programa en Java
 * Ejercicio 1.3 · Del pseudocódigo a Java (versión resuelta en clase)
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
 *   Programa Presentacion. El objetivo del programa es mostrar los datos del
 *   módulo de Programación (apartado 2).
 *   Cada Escribir del pseudocódigo pasa a ser un System.out.println y la coma
 *   que separa los datos pasa a ser el operador +.
 *
 * SALIDA ESPERADA
 *   Modulo: Programacion
 *   Ciclo: DAW
 *   Horas: 240 horas
 *
 * @author José Manuel Martínez
 */
// Apartado 1: la clase se llama Presentacion, como el algoritmo, y por eso el
// fichero se llama Presentacion.java.
// Apartado 2: el comentario de arriba es de tipo Javadoc (empieza por barra y dos
// asteriscos). Un comentario de bloque normal empieza por barra y un asterisco;
// los dos pueden ocupar varias líneas.
public class Presentacion {
    public static void main (String [] args) {
        // Apartado 3: comentario que se mantiene del algoritmo.
        //Muestra los datos del módulo
        System.out.println("Modulo: Programacion");
        System.out.println("Ciclo: DAW");
        // El + concatena: une el texto, el número 240 y otro texto.
        System.out.println("Horas: " + 240 + " horas");
        // Alternativa: guardar las horas en una variable y usarla al mostrar.
        // int horas = 240;
        // System.out.println("Horas: " + horas + " horas");
    }
}
