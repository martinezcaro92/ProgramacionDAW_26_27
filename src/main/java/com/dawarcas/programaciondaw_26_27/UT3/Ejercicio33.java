package com.dawarcas.programaciondaw_26_27.UT3;

/**
 * UT3 · Introducción a estructuras de datos (RA6)
 * Bloque 3 · Arrays
 * Ejercicio 3.3 · Del Para al for: la tabla del 7 (Medio · NetBeans · Visto en clase)
 *
 * ENUNCIADO
 *   Pseudocódigo (UT2):
 *
 *     Algoritmo TablaDel7
 *         Dimension tabla[10]
 *         Para i <- 1 Hasta 10 Con Paso 1 Hacer
 *             tabla[i] <- 7 * i
 *             Escribir "7 x ", i, " = ", tabla[i]
 *         FinPara
 *     FinAlgoritmo
 *
 *   1. Traduce el algoritmo a la clase TablaDel7.
 *   2. Recuerda: en Java el array empieza en 0.
 *   3. Pista: el multiplicador es i + 1.
 *
 * SOLUCIÓN
 *   En PSeInt el recorrido iba de 1 a 10; en Java el índice va de 0 a 9.
 *   Por eso el índice es i, pero el número por el que se multiplica es i + 1.
 *
 * SALIDA ESPERADA
 *   7 x 1 = 7
 *   7 x 2 = 14
 *   …
 *   7 x 10 = 70
 *
 * @author José Manuel Martínez
 */
public class Ejercicio33 {

    public static void main(String[] args) {
        // Dimension tabla[10] → array de 10 enteros (índices del 0 al 9).
        int[] tabla = new int[10];
        // Para i <- 1 Hasta 10 → for de 0 a 9 (apartado 2).
        for (int i = 0; i < tabla.length; i++) {
            // Apartado 3: en la posición i se guarda 7 por (i + 1).
            tabla[i] = 7 * (i + 1);
            System.out.println("7 x " + (i + 1) + " = " + tabla[i]);
        }
    }
}
