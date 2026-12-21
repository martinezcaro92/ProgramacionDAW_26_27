package com.dawarcas.programaciondaw_26_27.UT3;

/**
 * UT3 · Introducción a estructuras de datos (RA6)
 * Bloque 3 · Arrays
 * Ejercicio 3.2 · Notas del trimestre (Básico · NetBeans · Visto en clase)
 *
 * ENUNCIADO
 *   1. Clase Notas. Crea el array {6.5, 8.0, 4.75, 9.25, 7.0}.
 *   2. Recórrelo con un for mostrando Nota 1: 6.5, Nota 2: 8.0…
 *   3. Acumula la suma en el mismo bucle.
 *   4. Calcula y muestra la media con 2 decimales (Media: 7,10).
 *
 * QUÉ SE PRACTICA
 *   El recorrido de un array con un for y el patrón ACUMULADOR: una variable
 *   que empieza en 0 y a la que se suma un valor en cada vuelta.
 *
 * SALIDA ESPERADA
 *   Nota 1: 6.5
 *   Nota 2: 8.0
 *   Nota 3: 4.75
 *   Nota 4: 9.25
 *   Nota 5: 7.0
 *   Media: 7,10
 *
 * @author José Manuel Martínez
 */
public class Ejercicio32 {

    public static void main(String[] args) {
        // Apartado 1
        double[] notas = {6.5, 8.0, 4.75, 9.25, 7.0};
        double suma = 0;    // acumulador: empieza en 0
        // Apartado 2: i va de 0 a notas.length - 1 (de 0 a 4).
        for (int i = 0; i < notas.length; i++) {
            // El índice empieza en 0, pero las personas contamos desde 1: i + 1.
            System.out.println("Nota " + (i + 1) + ": " + notas[i]);
            // Apartado 3: se aprovecha la misma vuelta para ir sumando.
            suma = suma + notas[i];
        }
        // Apartado 4: se divide entre length y no entre 5, así funciona con
        // cualquier número de notas.
        double media = suma / notas.length;
        System.out.printf("Media: %.2f%n", media);
    }
}
