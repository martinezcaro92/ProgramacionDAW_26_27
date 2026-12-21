package com.dawarcas.programaciondaw_26_27.UT3;

/**
 * UT3 · Introducción a estructuras de datos (RA6)
 * Bloque 3 · Arrays
 * Ejercicio 3.1 · Dibuja el array (Básico · Papel · Visto en clase)
 *
 * ENUNCIADO
 *   int[] v = {4, 8, 15, 16, 23, 42};
 *
 *   1. Dibuja las casillas del array con su índice debajo.
 *   2. ¿Cuánto valen v[0], v[3], v.length y v[v.length - 1]?
 *   3. ¿Qué ocurre con v[6]?
 *   4. Tras ejecutar v[2] = v[0] + v[1];, ¿qué valor tiene la posición 2?
 *
 * SOLUCIÓN
 *   Apartado 1:
 *     valor   |  4 |  8 | 15 | 16 | 23 | 42 |
 *     índice     0    1    2    3    4    5
 *   Apartado 2: 4, 16, 6 y 42. El último índice es siempre length - 1.
 *   Apartado 3: el índice 6 no existe (van del 0 al 5). El programa compila,
 *     pero al ejecutarse se detiene con ArrayIndexOutOfBoundsException.
 *     Por eso esa línea está comentada.
 *   Apartado 4: v[2] pasa a valer 4 + 8 = 12 (el 15 se pierde).
 *
 * SALIDA ESPERADA
 *   v[0] = 4
 *   v[3] = 16
 *   v.length = 6
 *   v[v.length - 1] = 42
 *   v[2] = 12
 *
 * @author José Manuel Martínez
 */
public class Ejercicio31 {

    public static void main(String[] args) {
        int[] v = {4, 8, 15, 16, 23, 42};
        // Apartado 2
        System.out.println("v[0] = " + v[0]);                       // 4
        System.out.println("v[3] = " + v[3]);                       // 16
        System.out.println("v.length = " + v.length);               // 6
        System.out.println("v[v.length - 1] = " + v[v.length - 1]); // 42
        // Apartado 3: quita las dos barras de la línea siguiente para ver el error.
        // System.out.println(v[6]);  // ArrayIndexOutOfBoundsException: Index 6 out of bounds for length 6
        // Apartado 4: se lee v[0] y v[1], se suman y el resultado se guarda en v[2].
        v[2] = v[0] + v[1];
        System.out.println("v[2] = " + v[2]);                       // 12
    }
}
