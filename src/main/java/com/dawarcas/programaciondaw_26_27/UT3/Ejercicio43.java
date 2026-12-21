package com.dawarcas.programaciondaw_26_27.UT3;

import java.util.ArrayList;
import java.util.List;

/**
 * UT3 · Introducción a estructuras de datos (RA6)
 * Bloque 4 · Enum, List y ArrayList
 * Ejercicio 4.3 · Traza de una lista (Medio · Papel · Visto en clase)
 *
 * ENUNCIADO
 *   Dado el código del main:
 *   1. Dibuja el contenido de la lista después de cada instrucción.
 *   2. Escribe la salida de los tres println.
 *   3. ¿remove(1) borra el valor 1 o la posición 1?
 *
 * SOLUCIÓN
 *   Apartado 1: el comentario de cada línea muestra la lista tras ejecutarla.
 *   Apartado 2: [5, 25, 30], 3 y 25.
 *   Apartado 3: borra la POSICIÓN 1 (el 10). Cuando se pasa un int, Java
 *     entiende que es un índice. Para borrar el valor 1 habría que escribir
 *     nums.remove(Integer.valueOf(1)).
 *
 * SALIDA ESPERADA
 *   [5, 25, 30]
 *   3
 *   25
 *
 * @author José Manuel Martínez
 */
public class Ejercicio43 {

    public static void main(String[] args) {
        List<Integer> nums = new ArrayList<>();
        nums.add(10);           // [10]
        nums.add(20);           // [10, 20]
        nums.add(0, 5);         // [5, 10, 20]       inserta el 5 en la posición 0
        nums.add(30);           // [5, 10, 20, 30]
        nums.set(2, 25);        // [5, 10, 25, 30]   sustituye la posición 2
        nums.remove(1);         // [5, 25, 30]       borra la posición 1 (el 10)
        System.out.println(nums);
        System.out.println(nums.size());
        System.out.println(nums.get(1));
    }
}
