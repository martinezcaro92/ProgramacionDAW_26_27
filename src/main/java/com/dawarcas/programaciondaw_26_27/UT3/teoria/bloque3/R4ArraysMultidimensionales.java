package com.dawarcas.programaciondaw_26_27.UT3.teoria.bloque3;

import java.util.Arrays;

/**
 * UT3 · Bloque 3 · Arrays
 * Recurso 4 · Arrays multidimensionales (tres o más dimensiones)
 *
 * QUÉ VAS A APRENDER
 *   - Cómo se declara y se crea un array de tres dimensiones.
 *   - Cómo se obtiene el tamaño de cada dimensión con length.
 *   - Cómo recorrerlo con tres bucles anidados.
 *   - Cuándo tiene sentido usar más de dos dimensiones.
 *
 * LA IDEA CLAVE
 *   Igual que una matriz es un array de arrays, un array de tres dimensiones
 *   es un array de matrices. Piensa en un libro de hojas de cálculo:
 *     1.ª dimensión → la hoja (por ejemplo, la evaluación)
 *     2.ª dimensión → la fila (el alumno)
 *     3.ª dimensión → la columna (el módulo)
 *   notas[e][a][m] = nota de la evaluación e, alumno a, módulo m.
 *
 *   Tamaños: notas.length          → número de evaluaciones
 *            notas[0].length       → número de alumnos
 *            notas[0][0].length    → número de módulos
 *
 *   Hay un índice por dimensión: con 3 dimensiones se necesitan 3 índices
 *   y 3 bucles anidados para recorrerlo entero. En la práctica casi nunca se
 *   usan más de tres dimensiones porque el código se vuelve difícil de leer.
 *
 * @author José Manuel Martínez
 */
public class R4ArraysMultidimensionales {

    public static void main(String[] args) {

        // =====================================================================
        // 1. DECLARAR Y CREAR
        // =====================================================================
        System.out.println("=== 1. Declarar y crear ===");

        // (a) Con valores: 3 evaluaciones × 2 alumnos × 3 módulos.
        int[][][] notas = {
            { {6, 7, 5}, {8, 9, 7} },     // 1.ª evaluación: alumno 1, alumno 2
            { {7, 7, 6}, {9, 9, 8} },     // 2.ª evaluación
            { {8, 6, 7}, {10, 9, 9} }     // 3.ª evaluación
        };

        // (b) Con tamaño: plantas × aulas × puestos de un edificio.
        //     Todas las casillas empiezan en false (puesto libre).
        boolean[][][] ocupado = new boolean[2][3][4];
        ocupado[1][2][0] = true;    // planta 1, aula 2, puesto 0

        System.out.println("Evaluaciones: " + notas.length);
        System.out.println("Alumnos:      " + notas[0].length);
        System.out.println("Módulos:      " + notas[0][0].length);
        System.out.println("Nota de la 3.ª evaluación, alumno 2, módulo 1: " + notas[2][1][0]);
        System.out.println("Puestos del edificio: "
                + ocupado.length * ocupado[0].length * ocupado[0][0].length);
        // deepToString también sirve para 3 dimensiones.
        System.out.println("notas = " + Arrays.deepToString(notas));
        System.out.println();

        // =====================================================================
        // 2. RECORRER CON TRES BUCLES ANIDADOS
        //    e → evaluaciones · a → alumnos · m → módulos
        //    Cada bucle usa el length de SU nivel.
        // =====================================================================
        System.out.println("=== 2. Recorrido completo ===");
        for (int e = 0; e < notas.length; e++) {
            System.out.println("Evaluación " + (e + 1));
            for (int a = 0; a < notas[e].length; a++) {
                System.out.print("  Alumno " + (a + 1) + ": ");
                for (int m = 0; m < notas[e][a].length; m++) {
                    System.out.print(notas[e][a][m] + " ");
                }
                System.out.println();
            }
        }
        System.out.println();

        // =====================================================================
        // 3. CÁLCULOS: MEDIA DE CADA ALUMNO EN TODO EL CURSO
        //    Se elige qué dimensión va en el bucle externo según lo que se quiera
        //    calcular. Aquí: por cada alumno, se recorren evaluaciones y módulos.
        // =====================================================================
        System.out.println("=== 3. Media de cada alumno en el curso ===");
        for (int a = 0; a < notas[0].length; a++) {
            int suma = 0;
            int cuantas = 0;
            for (int e = 0; e < notas.length; e++) {
                for (int m = 0; m < notas[e][a].length; m++) {
                    suma += notas[e][a][m];
                    cuantas++;
                }
            }
            System.out.printf("Alumno %d: %.2f (%d notas)%n", a + 1, (double) suma / cuantas, cuantas);
        }
        System.out.println();

        // =====================================================================
        // 4. RECORRER CON for-each ANIDADOS
        //    notas es un array de int[][]; cada int[][] es un array de int[];
        //    cada int[] es un array de int.
        // =====================================================================
        System.out.println("=== 4. Total con for-each ===");
        int total = 0;
        for (int[][] evaluacion : notas) {
            for (int[] alumno : evaluacion) {
                for (int nota : alumno) {
                    total += nota;
                }
            }
        }
        System.out.println("Suma de todas las notas: " + total);
    }
}

/*
 * PRUEBA TÚ
 *   1. Calcula la media de cada evaluación (todas las notas de todos los
 *      alumnos de esa evaluación).
 *   2. Marca como ocupados todos los puestos de la planta 0: recorre sus aulas
 *      con un for y usa Arrays.fill(ocupado[0][aula], true). Muestra la planta
 *      con Arrays.deepToString(ocupado[0]).
 *   3. Piensa un ejemplo real con 3 dimensiones (por ejemplo, las temperaturas
 *      de cada hora de cada día de cada mes) y declara su array.
 */
