package com.dawarcas.programaciondaw_26_27.UT3;

/**
 * UT3 · Introducción a estructuras de datos (RA6)
 * Bloque 3 · Arrays
 * Ejercicio 3.10 · Días al derecho y al revés (Medio · NetBeans · Nuevo)
 *
 * ENUNCIADO
 *   1. Clase Dias. Crea un array String con los días de lunes a viernes.
 *   2. Muéstralos en una línea con un for-each.
 *   3. Muéstralos al revés en otra línea con un for que empiece en el último
 *      índice.
 *   4. Pista: for (int i = dias.length - 1; i >= 0; i--). El i-- resta 1 en
 *      cada vuelta.
 *
 * QUÉ SE PRACTICA
 *   - Dos formas de recorrer un array: for-each (siempre del primero al último)
 *     y for clásico (permite cualquier orden, por ejemplo hacia atrás).
 *   - Al final, un error típico: intentar mostrar un array con println.
 *
 * SALIDA ESPERADA
 *   lunes martes miercoles jueves viernes
 *   viernes jueves miercoles martes lunes
 *   [Ljava.lang.String;@1b6d3586    ← el número del final cambia en cada ejecución
 *
 * @author José Manuel Martínez
 */
public class Dias {
    public static void main(String[] args) {
        // Apartado 1: array de String inicializado con sus valores.
        String [] dias = {"lunes", "martes", "miercoles", "jueves", "viernes"};

        // Apartado 2: for-each. En cada vuelta, d es el siguiente día.
        // Se usa print (no println) para que todos salgan en la misma línea.
        for (String d : dias) {
            System.out.print(d + " ");
        }

        // Salto de línea para que los apartados 2 y 3 salgan en líneas diferentes.
        System.out.println();

        // Apartado 3: for clásico invertido. Empieza en el último índice
        // (length - 1 = 4) y baja hasta 0 restando 1 en cada vuelta (i--).
        for (int i = dias.length - 1; i>=0; i--){
            System.out.print(dias[i] + " ");
        }
        System.out.println();

        // Recordatorio: un array no se puede imprimir directamente con println.
        // En lugar de los días se muestra el tipo del array y un código interno.
        // Para ver su contenido hay que recorrerlo o usar Arrays.toString(dias).
        System.out.println(dias);
    }
}
