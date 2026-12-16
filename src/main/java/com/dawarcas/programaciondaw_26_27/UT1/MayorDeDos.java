package com.dawarcas.programaciondaw_26_27.UT1;

/**
 * UT1 · Introducción a la programación (RA1)
 * Actividad 4 · El mayor de dos números
 *
 * ENUNCIADO
 *   Objetivo: comprobar que una misma solución puede implementarse en distintos
 *   lenguajes de programación. Partiendo de este código en Java, lo ejecutarás,
 *   dibujarás su diagrama de flujo y obtendrás su versión en Python y JavaScript.
 *
 *   Tarea 1. Ejecutar en NetBeans
 *     - Crea la clase «MayorDeDos» en Source Packages y copia el código.
 *     - Ejecútalo con Run File.
 *     - Sustituye los valores de ejemplo por los tuyos: x = día de nacimiento
 *       e y = mes de nacimiento.
 *   Tarea 2. Lenguajes equivalentes con IA generativa
 *     - Obtén con una IA generativa el código equivalente en Python y JavaScript.
 *     - Ejecuta la versión de Python y comprueba que el resultado es el mismo.
 *
 * QUÉ SE PRACTICA
 *   - Los operadores relacionales (>) para comparar dos valores.
 *   - Una estructura alternativa doble (if / else).
 *
 * SALIDA ESPERADA (con los valores de este fichero)
 *   El mayor es: 15
 *
 * @author José Manuel Martínez
 */
public class MayorDeDos {

    public static void main(String[] args) {
        // ENTRADA: los dos números que se van a comparar.
        int x = 15; // Día de nacimiento (valor de ejemplo - modificar)
        int y = 7; // Mes de nacimiento (valor de ejemplo - modificar)

        // PROCESO Y SALIDA: si x es mayor que y se muestra x; si no, se muestra y.
        // Para pensar: si x e y son iguales, ¿qué rama se ejecuta?
        if (x > y) {
            System.out.println("El mayor es: " + x);
        } else {
            System.out.println("El mayor es: " + y);
        }
    }
}
