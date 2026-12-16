package com.dawarcas.programaciondaw_26_27.UT3;

/**
 * UT3 · Introducción a estructuras de datos (RA6)
 * Bloque 2 · Tipos de datos primitivos
 * Ejercicio 2.4 · Ficha del alumno con printf (Básico · NetBeans · Visto en clase)
 *
 * ENUNCIADO
 *   1. Clase Ficha. Declara nombre (String), edad (int), notaMedia (double),
 *      grupo (char) y repetidor (boolean).
 *   2. Declara la constante CURSO con valor 1.
 *   3. Muestra cada dato en una línea con printf y el marcador adecuado.
 *   4. La nota debe mostrarse con 2 decimales.
 *
 * QUÉ SE PRACTICA
 *   Los marcadores de printf, uno por tipo de dato:
 *     %s texto · %d entero · %c carácter · %.2f decimal con 2 cifras
 *     %b boolean · %n salto de línea
 *
 * SALIDA ESPERADA
 *   Nombre: Lucía
 *   Edad: 19 años
 *   Curso: 1º DAW, grupo A
 *   Nota media: 7,46
 *   Repetidor: false
 *
 *   Con el sistema en español, printf muestra la nota con coma decimal (7,46).
 *
 * @author José Manuel Martínez
 */
public class Ejercicio24 {

    public static void main(String[] args) {
        // Apartado 2: una constante se declara con final y su nombre va en mayúsculas.
        final int CURSO = 1;

        // Apartado 1: una variable de cada tipo.
        String nombre = "Lucía";
        int edad = 19;
        double notaMedia = 7.456;
        char grupo = 'A';
        boolean repetidor = false;

        // Apartado 3: cada marcador se sustituye por el valor que va detrás, en orden.
        System.out.printf("Nombre: %s%n", nombre);
        System.out.printf("Edad: %d años%n", edad);
        System.out.printf("Curso: %dº DAW, grupo %c%n", CURSO, grupo);
        // Apartado 4: %.2f redondea a 2 decimales (7.456 se muestra como 7,46).
        System.out.printf("Nota media: %.2f%n", notaMedia);
        System.out.printf("Repetidor: %b%n", repetidor);
    }
}
