package com.dawarcas.programaciondaw_26_27.UT1;

/**
 * UT1 · Introducción a la programación (RA1)
 * Actividad 5 · ¿Es mayor de edad?
 *
 * ENUNCIADO
 *   Objetivo: comprobar que una misma solución puede implementarse en distintos
 *   lenguajes de programación. Partiendo de este código en Java, lo ejecutarás,
 *   dibujarás su diagrama de flujo y obtendrás su versión en Python y JavaScript.
 *
 *   Tarea 1. Ejecutar en NetBeans
 *     - Crea la clase «MayorEdad» en Source Packages y copia el código.
 *     - Ejecútalo con Run File.
 *     - Sustituye el valor de ejemplo por tu edad actual.
 *   Tarea 2. Lenguajes equivalentes con IA generativa
 *     - Obtén con una IA generativa el código equivalente en Python y JavaScript.
 *     - Ejecuta la versión de Python y comprueba que el resultado es el mismo.
 *
 * QUÉ SE PRACTICA
 *   - El tipo boolean, que solo puede valer true o false.
 *   - Una estructura alternativa simple (if sin else).
 *
 * SALIDA ESPERADA (con el valor de este fichero)
 *   ¿Es mayor de edad? true
 *
 * @author José Manuel Martínez
 */
public class MayorEdad {

    public static void main(String[] args) {
        // ENTRADA: la edad que se va a comprobar.
        int edad = 20; // Tu edad actual (valor de ejemplo - modificar)

        // Variable boolean que empieza en false: suponemos que NO es mayor de edad.
        boolean esMayor = false;

        // PROCESO: solo si la edad es 18 o más cambiamos el valor a true.
        // Es un if simple: si la condición no se cumple, no se hace nada.
        if (edad >= 18) {
            esMayor = true;
        }

        // SALIDA: al concatenar un boolean con un texto se muestra "true" o "false".
        System.out.println("¿Es mayor de edad? " + esMayor);
    }
}
