package com.dawarcas.programaciondaw_26_27.UT4;

import java.util.Scanner;

/**
 * UT4 · Programación estructurada en Java (RA3)
 * Bloque 2 · Estructuras repetitivas
 * Ejercicio 2.4 · Figuras con asteriscos (Medio · 25 min)
 *
 * ENUNCIADO
 *   - Lee una altura h y dibuja con bucles anidados:
 *       a) Cuadrado   b) Triángulo   c) Triángulo invertido
 *       d) Pirámide centrada (espacios + asteriscos)
 *   - El bucle externo recorre las filas; el interno, las columnas.
 *   - Antes de programar, escribe en papel cuántos * hay en cada fila.
 *   Pista: en la pirámide, la fila f tiene h - f espacios y 2 * f - 1 asteriscos.
 *
 * QUÉ SE PRACTICA
 *   Los bucles anidados: por cada vuelta del bucle externo (una fila), el
 *   interno da todas sus vueltas (los asteriscos de esa fila). El println()
 *   va DESPUÉS del bucle interno, al terminar cada fila.
 *
 *   Tabla en papel con h = 4 (número de * en cada fila):
 *     fila   cuadrado   triángulo   invertido   pirámide (espacios + *)
 *      1        4           1           4             3 + 1
 *      2        4           2           3             2 + 3
 *      3        4           3           2             1 + 5
 *      4        4           4           1             0 + 7
 *
 * EJEMPLO DE EJECUCIÓN
 *   Altura: 3
 *   a) Cuadrado
 *   * * *
 *   * * *
 *   * * *
 *   b) Triángulo
 *   *
 *   * *
 *   * * *
 *   c) Triángulo invertido
 *   * * *
 *   * *
 *   *
 *   d) Pirámide
 *     *
 *    ***
 *   *****
 *
 * @author José Manuel Martínez
 */
public class Ejercicio24 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Altura: ");
        int h = sc.nextInt();

        // a) CUADRADO: h filas y h asteriscos en todas las filas.
        //    El interno no depende de la fila: siempre llega hasta h.
        System.out.println("a) Cuadrado");
        for (int fila = 1; fila <= h; fila++) {
            for (int col = 1; col <= h; col++) {
                System.out.print("* ");
            }
            System.out.println();      // fin de la fila: salto de línea
        }

        // b) TRIÁNGULO: la fila 1 tiene 1 asterisco, la 2 tiene 2…
        //    El interno llega hasta el número de fila (col <= fila).
        System.out.println("b) Triángulo");
        for (int fila = 1; fila <= h; fila++) {
            for (int col = 1; col <= fila; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // c) TRIÁNGULO INVERTIDO: el mismo bucle interno que en b), pero el
        //    externo cuenta hacia ATRÁS (de h a 1), así que la primera fila es
        //    la más larga.
        System.out.println("c) Triángulo invertido");
        for (int fila = h; fila >= 1; fila--) {
            for (int col = 1; col <= fila; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // d) PIRÁMIDE: cada fila tiene DOS bucles internos, uno detrás de otro:
        //    primero los espacios (h - fila) que la centran y después los
        //    asteriscos (2 * fila - 1: 1, 3, 5, 7…). Aquí el * va sin espacio
        //    detrás para que la pirámide quede compacta.
        System.out.println("d) Pirámide");
        for (int fila = 1; fila <= h; fila++) {
            for (int esp = 1; esp <= h - fila; esp++) {
                System.out.print(" ");
            }
            for (int col = 1; col <= 2 * fila - 1; col++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

}
