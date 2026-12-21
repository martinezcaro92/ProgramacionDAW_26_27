package com.dawarcas.programaciondaw_26_27.UT3;

/**
 * UT3 · Introducción a estructuras de datos (RA6)
 * Bloque 2 · Tipos de datos primitivos
 * Ejercicio 2.3 · Traza de conversiones (Medio · Papel · Visto en clase)
 *
 * ENUNCIADO
 *   1. Escribe el valor que muestra cada println del código.
 *   2. Explica en una frase por qué.
 *   3. Comprueba en NetBeans.
 *
 * SOLUCIÓN
 *   El apartado 1 es el número que aparece al principio del comentario de
 *   cada línea, y el apartado 2 es la explicación que lo sigue.
 *
 * SALIDA ESPERADA
 *   3
 *   1
 *   3.5
 *   9
 *   66
 *   B
 *   -128
 *
 * @author José Manuel Martínez
 */
public class Ejercicio23 {

    public static void main(String[] args) {
        int a = 7, b = 2;
        System.out.println(a / b);              // 3: división entera
        System.out.println(a % b);              // 1: resto
        System.out.println((double) a / b);     // 3.5: el casting se aplica antes de dividir
        System.out.println((int) 9.99);         // 9: el casting trunca
        char c = 'A';
        System.out.println(c + 1);              // 66: char + int da int
        System.out.println((char) (c + 1));     // B
        System.out.println((byte) 128);         // -128: desbordamiento
    }
}
