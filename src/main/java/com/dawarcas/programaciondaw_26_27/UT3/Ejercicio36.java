package com.dawarcas.programaciondaw_26_27.UT3;

/**
 * UT3 · Introducción a estructuras de datos (RA6)
 * Bloque 3 · Arrays
 * Ejercicio 3.6 · Notas por módulo (Medio · NetBeans · Visto en clase)
 *
 * ENUNCIADO
 *   int[][] notas = {
 *       {7, 5, 8, 6},
 *       {9, 8, 7, 10},
 *       {4, 6, 5, 7}
 *   };
 *
 *   1. Clase NotasModulos. Muestra las notas en forma de tabla con dos for
 *      anidados y \t.
 *   2. Calcula la media de cada alumno al final de su fila.
 *   3. Cuidado con la división entera.
 *
 * QUÉ SE PRACTICA
 *   El recorrido de una matriz con dos bucles anidados: el externo (i) recorre
 *   las filas (alumnos) y el interno (j) las columnas (módulos).
 *
 * SALIDA ESPERADA (columnas separadas por tabuladores)
 *   7   5   8   6    Media: 6.5
 *   9   8   7   10   Media: 8.5
 *   4   6   5   7    Media: 5.5
 *
 * @author José Manuel Martínez
 */
public class Ejercicio36 {

    public static void main(String[] args) {
        // Cada fila es un alumno y cada columna, la nota de un módulo.
        int[][] notas = {
            {7, 5, 8, 6},
            {9, 8, 7, 10},
            {4, 6, 5, 7}};

        // Apartado 1: bucle externo, una vuelta por fila (alumno).
        for (int i = 0; i < notas.length; i++) {
            // La suma se pone a 0 al empezar cada fila: cada alumno tiene su media.
            int suma = 0;
            // Bucle interno, una vuelta por columna (módulo) de la fila i.
            for (int j = 0; j < notas[i].length; j++) {
                // print + \t: las notas de una fila salen en la misma línea, en columnas.
                System.out.print(notas[i][j] + "\t");
                suma += notas[i][j];
            }
            // Apartados 2 y 3: suma y length son int. Sin el casting a double,
            // 26 / 4 daría 6 en lugar de 6.5.
            double media = (double) suma / notas[i].length;
            // println al final de la fila: salta de línea para el siguiente alumno.
            System.out.println("Media: " + media);
        }
    }
}
