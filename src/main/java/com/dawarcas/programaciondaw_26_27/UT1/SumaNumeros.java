package com.dawarcas.programaciondaw_26_27.UT1;

/**
 * UT1 · Introducción a la programación (RA1)
 * Actividad 1 · Suma de dos números
 *
 * ENUNCIADO
 *   Objetivo: comprobar que una misma solución puede implementarse en distintos
 *   lenguajes de programación. Partiendo de este código en Java, lo ejecutarás,
 *   dibujarás su diagrama de flujo y obtendrás su versión en Python y JavaScript.
 *
 *   Tarea 1. Ejecutar en NetBeans
 *     - Crea la clase «SumaNumeros» en Source Packages y copia el código.
 *     - Ejecútalo con Run File.
 *     - Sustituye los valores de ejemplo por los tuyos: a = día de nacimiento
 *       y b = mes de nacimiento.
 *   Tarea 2. Lenguajes equivalentes con IA generativa
 *     - Obtén con una IA generativa el código equivalente en Python y JavaScript.
 *     - Ejecuta la versión de Python y comprueba que el resultado es el mismo.
 *
 * QUÉ SE PRACTICA
 *   El esquema entrada → proceso → salida, que ya conoces del pseudocódigo:
 *   los datos (a y b), el cálculo (suma) y el resultado por pantalla.
 *
 * SALIDA ESPERADA (con los valores de este fichero)
 *   La suma de 26 y 1 es: 27
 *
 * @author José Manuel Martínez
 */
public class SumaNumeros {

    public static void main(String[] args) {
        // ENTRADA: dos variables enteras (int) con valores fijos.
        // Cámbialos por tu día y tu mes de nacimiento.
        int a = 26; // Día de nacimiento (valor de ejemplo - modificar)
        int b = 1; // Mes de nacimiento (valor de ejemplo - modificar)

        // PROCESO: se calcula la suma y se guarda en una tercera variable.
        int suma = a + b;

        // SALIDA: el operador + une (concatena) los textos con los números.
        System.out.println("La suma de " + a + " y " + b + " es: " + suma);
    }
}
