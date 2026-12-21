package com.dawarcas.programaciondaw_26_27.UT3;

/**
 * UT3 · Introducción a estructuras de datos (RA6)
 * Bloque 2 · Tipos de datos primitivos
 * Ejercicio 2.2 · ¿Compila o no compila? (Básico · Papel · Visto en clase)
 *
 * ENUNCIADO
 *   int a = 3.5;              // 1
 *   long b = 3000000000;      // 2
 *   float c = 1.5;            // 3
 *   char d = "A";             // 4
 *   boolean e = 0;            // 5
 *   byte f = 100;             // 6
 *   double g = 10;            // 7
 *   int h = 'A';              // 8
 *
 *   1. Indica si cada línea compila.
 *   2. Si no compila, explica el motivo y escribe la versión corregida.
 *   3. Comprueba tus respuestas en NetBeans.
 *
 * SOLUCIÓN
 *   Las líneas 1 a 5 NO compilan: en el código aparecen ya corregidas y, en el
 *   comentario de la derecha, la versión original y el motivo del error.
 *   Las líneas 6 a 8 SÍ compilan tal cual.
 *
 * SALIDA ESPERADA
 *   3 3000000000 1.5 A false 100 10.0 65
 *
 * @author José Manuel Martínez
 */
public class Ejercicio22 {

    public static void main(String[] args) {
        int a = (int) 3.5;          // 1) int a = 3.5;        pérdida de precisión
        long b = 3000000000L;       // 2) long b = 3000000000; literal int fuera de rango
        float c = 1.5f;             // 3) float c = 1.5;      1.5 es un literal double
        char d = 'A';               // 4) char d = "A";       comillas dobles = String
        boolean e = false;          // 5) boolean e = 0;      no hay 0/1 lógicos
        byte f = 100;               // 6) compila: 100 cabe en un byte
        double g = 10;              // 7) compila: vale 10.0
        int h = 'A';                // 8) compila: vale 65

        // Apartado 3: si todas las líneas compilan, el programa muestra sus valores.
        // Fíjate en que g sale como 10.0 y h como 65 (el código del carácter 'A').
        System.out.println(a + " " + b + " " + c + " " + d + " " + e + " " + f + " " + g + " " + h);
    }
}
