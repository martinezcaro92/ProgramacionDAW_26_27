package com.dawarcas.programaciondaw_26_27.UT1;

/**
 * UT1 · Introducción a la programación (RA1)
 * Actividad 3 · Clasificación por edad
 *
 * ENUNCIADO
 *   Objetivo: comprobar que una misma solución puede implementarse en distintos
 *   lenguajes de programación. Partiendo de este código en Java, lo ejecutarás,
 *   dibujarás su diagrama de flujo y obtendrás su versión en Python y JavaScript.
 *
 *   Tarea 1. Ejecutar en NetBeans
 *     - Crea la clase «ClasificacionEdad» en Source Packages y copia el código.
 *     - Ejecútalo con Run File.
 *     - Sustituye el valor de ejemplo por tu edad.
 *   Tarea 2. Lenguajes equivalentes con IA generativa
 *     - Obtén con una IA generativa el código equivalente en Python y JavaScript.
 *     - Ejecuta la versión de Python y comprueba que el resultado es el mismo.
 *
 * QUÉ SE PRACTICA
 *   Una estructura alternativa múltiple (if / else if / else): se comprueban
 *   las condiciones en orden y solo se ejecuta el primer bloque que se cumple.
 *
 *     edad < 13          → Niño
 *     13 <= edad < 18    → Adolescente
 *     18 <= edad < 65    → Adulto
 *     edad >= 65         → Mayor
 *
 * SALIDA ESPERADA (con el valor de este fichero)
 *   Adulto
 *
 * @author José Manuel Martínez
 */
public class ClasificacionEdad {

    public static void main(String[] args) {
        // ENTRADA: la edad que se va a clasificar.
        int edad = 34; // Tu edad (valor de ejemplo - modificar)

        // PROCESO Y SALIDA: las condiciones se evalúan de arriba abajo.
        // Si llegamos al segundo else if es porque ya sabemos que edad >= 13,
        // por eso no hace falta escribir (edad >= 13 && edad < 18).
        if (edad < 13) {
            System.out.println("Niño");
        } else if (edad < 18) {
            System.out.println("Adolescente");
        } else if (edad < 65) {
            System.out.println("Adulto");
        } else {
            // Ninguna condición anterior se ha cumplido: edad >= 65.
            System.out.println("Mayor");
        }
    }
}
