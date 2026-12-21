package com.dawarcas.programaciondaw_26_27.UT3;

/**
 * UT3 · Introducción a estructuras de datos (RA6)
 * Bloque 1 · Mi primer programa en Java
 * Ejercicio 1.2 · ¿Qué se muestra? (Básico · Papel · Visto en clase)
 *
 * ENUNCIADO
 *   1. Sin ejecutar, escribe exactamente la salida de este programa.
 *   2. Marca dónde hay saltos de línea y tabuladores.
 *   3. Después, compruébalo en NetBeans (clase QueSeMuestra).
 *
 * QUÉ SE PRACTICA
 *   - La diferencia entre print (no salta de línea) y println (sí salta).
 *   - Las secuencias de escape \t (tabulador) y \n (salto de línea).
 *
 * SALIDA ESPERADA (los apartados 1 y 2 resueltos)
 *   Java 25
 *   Curso[TAB]2026/27
 *   Línea 1
 *   Línea 2
 *   Fin            ← sin salto de línea al final
 *
 * @author José Manuel Martínez
 */
public class Ejercicio12 {

    public static void main(String[] args) {
        // print escribe el texto y deja el cursor en la misma línea:
        // las dos sentencias siguientes forman juntas "Java 25".
        System.out.print("Java ");
        System.out.print("25");
        System.out.println();                     // solo salta de línea
        System.out.println("Curso\t2026/27");     // \t: tabulador
        System.out.println("Línea 1\nLínea 2");   // \n: salto de línea
        System.out.print("Fin");                  // print: sin salto final
    }
}
