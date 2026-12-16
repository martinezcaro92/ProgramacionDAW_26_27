package com.dawarcas.programaciondaw_26_27.UT4;

/**
 * UT4 · Programación estructurada en Java (RA3)
 * Bloque 2 · Estructuras repetitivas
 * Ejemplo de clase · El bucle while
 *
 * OBJETIVO
 *   Ver cómo funciona un while: comprueba la condición ANTES de cada vuelta
 *   y repite el cuerpo MIENTRAS sea verdadera.
 *   - Si la condición es false desde el principio, el cuerpo no se ejecuta nunca.
 *   - Dentro del cuerpo algo debe cambiar la condición; si no, el bucle sería
 *     infinito.
 *   Equivale al Mientras … Hacer … FinMientras de PSeInt (UT2).
 *
 * TRAZA
 *   i = 0 → 0 <= 3 sí → muestra 0, i = 1
 *   i = 1 → 1 <= 3 sí → muestra 1, i = 2
 *   i = 2 → 2 <= 3 sí → muestra 2, i = 3
 *   i = 3 → 3 <= 3 sí → muestra 3, i = 4
 *   i = 4 → 4 <= 3 no → termina el bucle
 *
 * SALIDA ESPERADA
 *   0
 *   1
 *   2
 *   3
 *
 * @author José Manuel Martínez
 */
public class BucleWhile {
    public static void main(String[] args) {
        // 1. Inicialización de la variable que controla el bucle.
        int i = 0;

        // 2. Condición: se comprueba antes de cada vuelta.
        while (i<=3) {
            System.out.println(i);
            // 3. Actualización: sin el i++ la condición siempre sería true
            //    y el bucle no terminaría nunca.
            i++;
        }
    }
}
