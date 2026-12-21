package com.dawarcas.programaciondaw_26_27.UT3;

/**
 * UT3 · Introducción a estructuras de datos (RA6)
 * Bloque 3 · Arrays
 * Ejercicio 3.7 · El edificio del instituto (Reto · NetBeans · Visto en clase)
 *
 * ENUNCIADO
 *   1. Clase Edificio. Crea int[][][] alumnos = new int[3][2][4];
 *      (plantas, pasillos, aulas).
 *   2. Guarda 25 alumnos en el aula [1][0][2].
 *   3. Muestra plantas, pasillos por planta, aulas por pasillo y total de
 *      aulas usando length.
 *   4. ¿Qué valor tiene el aula [2][1][3]? ¿Por qué?
 *   5. Ampliación: rellena todas las aulas con 20 usando tres for anidados y
 *      muestra el total de alumnos.
 *
 * SOLUCIÓN
 *   Apartado 3: 3 plantas, 2 pasillos, 4 aulas: 3 × 2 × 4 = 24 aulas.
 *   Apartado 4: vale 0, porque nunca se le ha asignado nada y 0 es el valor
 *     por defecto de los int en un array.
 *   Apartado 5: 24 aulas × 20 alumnos = 480.
 *
 * SALIDA ESPERADA
 *   Plantas: 3
 *   Pasillos por planta: 2
 *   Aulas por pasillo: 4
 *   Total aulas: 24
 *   Aula [1][0][2]: 25
 *   Aula [2][1][3]: 0
 *   Total de alumnos: 480
 *
 * @author José Manuel Martínez
 */
public class Ejercicio37 {

    public static void main(String[] args) {
        // Apartado 1: array de tres dimensiones, todo a 0 al crearlo.
        int[][][] alumnos = new int[3][2][4];   // plantas, pasillos, aulas
        // Apartado 2: planta 1, pasillo 0, aula 2.
        alumnos[1][0][2] = 25;

        // Apartado 3: cada nivel tiene su propio length.
        System.out.println("Plantas: " + alumnos.length);
        System.out.println("Pasillos por planta: " + alumnos[0].length);
        System.out.println("Aulas por pasillo: " + alumnos[0][0].length);
        System.out.println("Total aulas: "
                + alumnos.length * alumnos[0].length * alumnos[0][0].length);
        // Apartado 4
        System.out.println("Aula [1][0][2]: " + alumnos[1][0][2]);
        System.out.println("Aula [2][1][3]: " + alumnos[2][1][3]);

        // Apartado 5 (ampliación): un bucle por dimensión.
        // p recorre plantas, s pasillos y a aulas.
        int total = 0;
        for (int p = 0; p < alumnos.length; p++) {
            for (int s = 0; s < alumnos[p].length; s++) {
                for (int a = 0; a < alumnos[p][s].length; a++) {
                    alumnos[p][s][a] = 20;
                    total += alumnos[p][s][a];
                }
            }
        }
        System.out.println("Total de alumnos: " + total);
    }
}
