package com.dawarcas.programaciondaw_26_27.UT3;

/**
 * UT3 · Introducción a estructuras de datos (RA6)
 * Bloque 3 · Arrays
 * Ejercicio 3.4 · Temperaturas de la semana (Medio · NetBeans · Visto en clase)
 *
 * ENUNCIADO
 *   double[] temps = {18.5, 21.0, 24.3, 22.8, 19.6, 25.1, 23.4};
 *
 *   1. Clase Temperaturas. Recorre el array con for-each y calcula la media.
 *   2. Calcula la máxima y la mínima con Math.max(a, b) y Math.min(a, b).
 *   3. Pista: empieza con double max = temps[0];.
 *
 * QUÉ SE PRACTICA
 *   - El for-each: recorre todos los elementos sin usar índices.
 *   - Buscar el máximo y el mínimo de un array.
 *
 * SALIDA ESPERADA
 *   Media: 22,1 ºC
 *   Máxima: 25.1 ºC
 *   Mínima: 18.5 ºC
 *
 * @author José Manuel Martínez
 */
public class Ejercicio34 {

    public static void main(String[] args) {
        double[] temps = {18.5, 21.0, 24.3, 22.8, 19.6, 25.1, 23.4};
        double suma = 0;
        // Apartado 3: max y min empiezan con el primer elemento, no con 0.
        // Si min empezara en 0, ninguna temperatura sería menor y saldría 0.
        double max = temps[0];
        double min = temps[0];
        // Apartado 1: en cada vuelta, t toma el valor del siguiente elemento.
        for (double t : temps) {
            suma += t;
            // Apartado 2: Math.max devuelve el mayor de los dos valores.
            max = Math.max(max, t);
            min = Math.min(min, t);
        }
        System.out.printf("Media: %.1f ºC%n", suma / temps.length);
        System.out.println("Máxima: " + max + " ºC");
        System.out.println("Mínima: " + min + " ºC");
    }
}
