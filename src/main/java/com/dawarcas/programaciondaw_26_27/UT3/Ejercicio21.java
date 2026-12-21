package com.dawarcas.programaciondaw_26_27.UT3;

/**
 * UT3 · Introducción a estructuras de datos (RA6)
 * Bloque 2 · Tipos de datos primitivos
 * Ejercicio 2.1 · Elige el tipo (Básico · Papel · Visto en clase)
 *
 * ENUNCIADO
 *   Completa la tabla: elige el tipo primitivo (o String) más adecuado y
 *   escribe una declaración de ejemplo.
 *     a) Edad de una persona
 *     b) Precio de un producto
 *     c) Letra del DNI
 *     d) ¿Ha aprobado?
 *     e) Población mundial (unos 8.200 millones)
 *     f) Temperatura con decimales
 *     g) Número de alumnos de una clase
 *     h) Milisegundos desde el 1-1-1970
 *
 * SOLUCIÓN
 *   Cada línea del main es la declaración de ejemplo de un apartado; el
 *   comentario de la derecha indica la letra y alternativas válidas.
 *   Idea clave: se elige el tipo según la clase de dato (entero, decimal,
 *   carácter, sí/no) y según lo grande que pueda llegar a ser.
 *
 * SALIDA ESPERADA (la última línea cambia en cada ejecución)
 *   19 19.99 Z true
 *   8200000000 21.5 30
 *   (milisegundos actuales, por ejemplo 1797436800000)
 *
 * @author José Manuel Martínez
 */
public class Ejercicio21 {

    public static void main(String[] args) {
        int edad = 19;                              // a) byte también sería válido
        double precio = 19.99;                      // b) en aplicaciones reales: BigDecimal
        char letraDni = 'Z';                        // c) un solo carácter
        boolean aprobado = true;                    // d) solo true o false
        long poblacionMundial = 8_200_000_000L;     // e) no cabe en un int
        double temperatura = 21.5;                  // f) float con 21.5f también es válido
        int alumnos = 30;                           // g) byte o short también caben
        long milisegundos = System.currentTimeMillis(); // h) devuelve un long

        // Se muestran los valores para comprobar que todas las declaraciones son correctas.
        // En e) el guion bajo (8_200_000_000L) solo facilita la lectura: no se muestra.
        System.out.println(edad + " " + precio + " " + letraDni + " " + aprobado);
        System.out.println(poblacionMundial + " " + temperatura + " " + alumnos);
        System.out.println(milisegundos);
    }
}
