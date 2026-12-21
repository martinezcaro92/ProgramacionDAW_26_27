package com.dawarcas.programaciondaw_26_27.UT3;

import java.util.Arrays;

/**
 * UT3 · Introducción a estructuras de datos (RA6)
 * Bloque 3 · Arrays
 * Ejercicio 3.5 · La sala de cine (Medio · NetBeans · Visto en clase)
 *
 * ENUNCIADO
 *   1. Clase Cine. Crea una matriz boolean de 3 filas y 4 butacas.
 *   2. Marca como ocupadas (true) las butacas [0][1], [1][0] y [2][3].
 *   3. Muestra la sala con Arrays.deepToString.
 *   4. Muestra el número de filas, butacas por fila y total usando length.
 *   5. Muestra cada fila con un for y Arrays.toString.
 *
 * QUÉ SE PRACTICA
 *   - Las matrices (arrays de dos dimensiones): [fila][columna].
 *   - Los valores por defecto: una matriz boolean nueva está llena de false.
 *   - matriz.length es el número de filas y matriz[0].length el de columnas.
 *
 * SALIDA ESPERADA
 *   [[false, true, false, false], [true, false, false, false], [false, false, false, true]]
 *   Filas: 3
 *   Butacas por fila: 4
 *   Total butacas: 12
 *   Fila 1: [false, true, false, false]
 *   Fila 2: [true, false, false, false]
 *   Fila 3: [false, false, false, true]
 *
 * @author José Manuel Martínez
 */
public class Ejercicio35 {

    public static void main(String[] args) {
        // Apartado 1: todas las butacas empiezan libres (false).
        boolean[][] sala = new boolean[3][4];   // 3 filas, 4 butacas
        // Apartado 2: [fila][butaca], los dos índices empiezan en 0.
        sala[0][1] = true;
        sala[1][0] = true;
        sala[2][3] = true;

        // Apartado 3: deepToString muestra la matriz completa en una línea.
        System.out.println(Arrays.deepToString(sala));
        // Apartado 4
        System.out.println("Filas: " + sala.length);
        System.out.println("Butacas por fila: " + sala[0].length);
        System.out.println("Total butacas: " + sala.length * sala[0].length);

        // Apartado 5: sala[i] es la fila i, que es un array normal de boolean.
        for (int i = 0; i < sala.length; i++) {
            System.out.println("Fila " + (i + 1) + ": " + Arrays.toString(sala[i]));
        }
    }
}
