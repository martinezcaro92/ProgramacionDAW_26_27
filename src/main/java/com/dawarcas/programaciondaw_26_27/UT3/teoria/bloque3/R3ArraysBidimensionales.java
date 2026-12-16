package com.dawarcas.programaciondaw_26_27.UT3.teoria.bloque3;

import java.util.Arrays;

/**
 * UT3 · Bloque 3 · Arrays
 * Recurso 3 · Arrays bidimensionales (matrices)
 *
 * QUÉ VAS A APRENDER
 *   - Qué es una matriz y cómo se declara y se crea.
 *   - Cómo saber el número de filas y de columnas con length.
 *   - Cómo recorrerla por filas y por columnas con dos bucles anidados.
 *   - Cálculos típicos: totales por fila, por columna, total general y diagonal.
 *   - Las matrices irregulares: filas de distinto tamaño.
 *
 * LA IDEA CLAVE
 *   Una matriz es un array de arrays: cada fila es un array normal.
 *
 *                    columna 0  columna 1  columna 2  columna 3
 *       fila 0   →  |    7    |    5    |    8    |    6    |   notas[0]
 *       fila 1   →  |    9    |    8    |    7    |   10    |   notas[1]
 *       fila 2   →  |    4    |    6    |    5    |    7    |   notas[2]
 *
 *   notas[1][3] es la fila 1, columna 3 → 10   (siempre [fila][columna])
 *   notas.length      → número de FILAS (3)
 *   notas[0].length   → número de COLUMNAS de la fila 0 (4)
 *
 * @author José Manuel Martínez
 */
public class R3ArraysBidimensionales {

    public static void main(String[] args) {

        // =====================================================================
        // 1. FORMAS DE DECLARAR Y CREAR UNA MATRIZ
        // =====================================================================
        System.out.println("=== 1. Declarar y crear ===");

        // (a) Con valores: una llave por fila.
        //     Filas = alumnos · columnas = módulos.
        int[][] notas = {
            {7, 5, 8, 6},
            {9, 8, 7, 10},
            {4, 6, 5, 7}
        };

        // (b) Con tamaño: new tipo[filas][columnas]. Todo a su valor por defecto.
        boolean[][] butacas = new boolean[2][5];
        butacas[1][3] = true;

        // (c) Matriz de char: por ejemplo, un tablero de tres en raya.
        char[][] tablero = {
            {'X', 'O', ' '},
            {' ', 'X', ' '},
            {'O', ' ', 'X'}
        };

        // Arrays.deepToString muestra la matriz completa en una sola línea.
        // (Arrays.toString con una matriz mostraría solo las referencias de las filas.)
        System.out.println("notas   = " + Arrays.deepToString(notas));
        System.out.println("butacas = " + Arrays.deepToString(butacas));
        System.out.println("Filas: " + notas.length + " · Columnas: " + notas[0].length
                + " · Elementos: " + notas.length * notas[0].length);
        System.out.println("notas[1][3] = " + notas[1][3]);
        System.out.println();

        // =====================================================================
        // 2. RECORRER POR FILAS (el recorrido más habitual)
        //    El bucle EXTERNO recorre las filas (i) y el INTERNO, las columnas (j)
        //    de cada fila. El println va al terminar cada fila.
        // =====================================================================
        System.out.println("=== 2. Recorrido por filas ===");
        for (int i = 0; i < notas.length; i++) {
            for (int j = 0; j < notas[i].length; j++) {
                System.out.print(notas[i][j] + "\t");
            }
            System.out.println();   // fin de la fila: salto de línea
        }
        System.out.println();

        // Lo mismo, como una tabla con encabezados usando printf.
        System.out.printf("%-8s%5s%5s%5s%5s%n", "", "M1", "M2", "M3", "M4");
        for (int i = 0; i < notas.length; i++) {
            System.out.printf("%-8s", "Alumno " + (i + 1));
            for (int j = 0; j < notas[i].length; j++) {
                System.out.printf("%5d", notas[i][j]);
            }
            System.out.println();
        }
        System.out.println();

        // El tablero, recorrido con for-each anidados (solo lectura).
        for (char[] fila : tablero) {           // cada fila es un char[]
            for (char casilla : fila) {         // cada casilla es un char
                System.out.print("[" + casilla + "]");
            }
            System.out.println();
        }
        System.out.println();

        // =====================================================================
        // 3. TOTALES POR FILA, POR COLUMNA Y GENERAL
        // =====================================================================
        System.out.println("=== 3. Totales ===");

        // Por fila (media de cada alumno): la suma se reinicia en CADA fila.
        int total = 0;
        for (int i = 0; i < notas.length; i++) {
            int sumaFila = 0;
            for (int j = 0; j < notas[i].length; j++) {
                sumaFila += notas[i][j];
            }
            total += sumaFila;
            System.out.printf("Media del alumno %d: %.2f%n", i + 1, (double) sumaFila / notas[i].length);
        }

        // Por columna (media de cada módulo): se intercambian los bucles. El
        // EXTERNO recorre las columnas (j) y el INTERNO, las filas (i).
        for (int j = 0; j < notas[0].length; j++) {
            int sumaColumna = 0;
            for (int i = 0; i < notas.length; i++) {
                sumaColumna += notas[i][j];
            }
            System.out.printf("Media del módulo %d: %.2f%n", j + 1, (double) sumaColumna / notas.length);
        }
        System.out.println("Total de todas las notas: " + total);
        System.out.println();

        // =====================================================================
        // 4. LA DIAGONAL PRINCIPAL (solo en matrices cuadradas)
        //    Son las casillas en las que fila == columna: [0][0], [1][1], [2][2]…
        //    Basta con UN bucle.
        // =====================================================================
        System.out.println("=== 4. Diagonal principal del tablero ===");
        for (int i = 0; i < tablero.length; i++) {
            System.out.print(tablero[i][i] + " ");
        }
        System.out.println();
        System.out.println();

        // =====================================================================
        // 5. MATRICES IRREGULARES
        //    Como cada fila es un array, las filas pueden tener tamaños distintos.
        //    Se crea indicando solo el número de filas y después cada fila.
        //    Por eso, en los bucles, se usa notas[i].length y no notas[0].length.
        // =====================================================================
        System.out.println("=== 5. Matriz irregular ===");
        int[][] triangulo = new int[4][];   // 4 filas, todavía sin columnas
        for (int i = 0; i < triangulo.length; i++) {
            triangulo[i] = new int[i + 1];  // la fila i tiene i + 1 columnas
            Arrays.fill(triangulo[i], i + 1);
        }
        for (int[] fila : triangulo) {
            System.out.println("Columnas: " + fila.length + " → " + Arrays.toString(fila));
        }
    }
}

/*
 * PRUEBA TÚ
 *   1. Añade una cuarta fila (un alumno más) a notas y comprueba que todo sigue
 *      funcionando sin cambiar los bucles. ¿Por qué?
 *   2. Muestra la nota máxima de cada módulo (columna) con Math.max.
 *   3. Crea una matriz 10 × 10 con la tabla de multiplicar y muéstrala alineada
 *      con printf("%4d", …).
 *   4. Muestra la otra diagonal del tablero: [0][2], [1][1], [2][0].
 */
