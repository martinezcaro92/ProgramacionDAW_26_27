package com.dawarcas.programaciondaw_26_27.UT3;

/**
 * UT3 · Introducción a estructuras de datos (RA6)
 * Bloque 2 · Tipos de datos primitivos
 * Ejercicio 2.5 · Compra con IVA (Medio · NetBeans · Visto en clase)
 *
 * ENUNCIADO
 *   Pseudocódigo (UT2):
 *
 *     Algoritmo Compra
 *         Definir precio Como Real
 *         Definir unidades Como Entero
 *         Definir total Como Real
 *         precio <- 10.00
 *         unidades <- 3
 *         total <- precio * unidades * 1.21
 *         Escribir "Total con IVA: ", total
 *     FinAlgoritmo
 *
 *   1. Traduce el algoritmo a la clase Compra.
 *   2. Sustituye el número 1.21 por la constante IVA = 0.21.
 *   3. Comenta cada variable.
 *   4. Muestra el total con 2 decimales y el símbolo €.
 *
 * SOLUCIÓN
 *   Real pasa a double, Entero pasa a int, la flecha de asignación pasa a =
 *   y Escribir pasa a printf. Multiplicar por (1 + IVA) es lo mismo que
 *   multiplicar por 1.21, pero así el 21 % tiene nombre y es fácil de cambiar.
 *
 * SALIDA ESPERADA
 *   Total con IVA: 36,30 €     (36.30 € con el sistema en inglés)
 *
 * @author José Manuel Martínez
 */
public class Ejercicio25 {

    public static void main(String[] args) {
        // Apartados 2 y 3: constante con final y un comentario en cada variable.
        final double IVA = 0.21;        // constante: IVA general
        double precio = 10.00;          // precio unitario
        int unidades = 3;               // número de unidades
        // Apartado 1: el cálculo del algoritmo, ya con la constante.
        double total = precio * unidades * (1 + IVA);
        // Apartado 4: %.2f muestra 2 decimales y el € se escribe dentro del texto.
        System.out.printf("Total con IVA: %.2f €%n", total);
    }
}
