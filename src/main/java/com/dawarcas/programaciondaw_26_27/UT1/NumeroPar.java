package com.dawarcas.programaciondaw_26_27.UT1;

/**
 * UT1 · Introducción a la programación (RA1)
 * Actividad 2 · ¿Número par o impar?
 *
 * ENUNCIADO
 *   Objetivo: comprobar que una misma solución puede implementarse en distintos
 *   lenguajes de programación. Partiendo de este código en Java, lo ejecutarás,
 *   dibujarás su diagrama de flujo y obtendrás su versión en Python y JavaScript.
 *
 *   Tarea 1. Ejecutar en NetBeans
 *     - Crea la clase «NumeroPar» en Source Packages y copia el código.
 *     - Ejecútalo con Run File.
 *     - Sustituye el valor de ejemplo por tu día de nacimiento.
 *   Tarea 2. Lenguajes equivalentes con IA generativa
 *     - Obtén con una IA generativa el código equivalente en Python y JavaScript.
 *     - Ejecuta la versión de Python y comprueba que el resultado es el mismo.
 *
 * QUÉ SE PRACTICA
 *   - El operador resto (%): un número es par si al dividirlo entre 2 el resto es 0.
 *   - Una estructura alternativa doble (if / else): el Si … SiNo del pseudocódigo.
 *
 * SALIDA ESPERADA (con el valor de este fichero)
 *   26 es par
 *
 * @author José Manuel Martínez
 */
public class NumeroPar {

    public static void main(String[] args) {
        // ENTRADA: el número que queremos analizar.
        int numero = 26; // Día de nacimiento (valor de ejemplo - modificar)

        // PROCESO Y SALIDA: numero % 2 es el resto de dividir entre 2.
        // Si el resto es 0, el número es par; en cualquier otro caso, es impar.
        if (numero % 2 == 0) {
            System.out.println(numero + " es par");
        } else {
            System.out.println(numero + " es impar");
        }
    }
}
