package com.dawarcas.programaciondaw_26_27.UT3;

import java.util.ArrayList;
import java.util.List;

/**
 * UT3 · Introducción a estructuras de datos (RA6)
 * Bloque 4 · Enum, List y ArrayList
 * Ejemplo de clase · List.of y los métodos de Java 21 para listas
 *
 * OBJETIVO
 *   Explicación hecha en clase (no es un ejercicio del cuaderno). Muestra:
 *   - Cómo crear una lista modificable a partir de List.of, que es inmutable.
 *   - Los métodos que añade Java 21 a las listas: addFirst, addLast,
 *     getFirst, getLast y reversed.
 *   Es la base de los ejercicios 4.4, 4.5 y 4.6.
 *
 * SALIDA ESPERADA
 *   dom
 *   jue
 *   [jue, mie, mar, lun, dom]
 *
 * @author José Manuel Martínez
 */
public class ExplicarListOf {

    public static void main(String[] args) {
        // OPCIÓN 1 (comentada): en dos pasos, con una variable auxiliar "dias".
        //List<String> dias = List.of("lun", "mar", "mie");  // inmutable
        //List<String> tareas = new ArrayList<>(dias);       // copia modificable

        // OPCIÓN 2: todo en una sola línea. List.of crea la lista inmutable y
        // new ArrayList<>(...) hace una copia que sí se puede modificar.
        List<String> tareas = new ArrayList<>(List.of("lun", "mar", "mie"));       // copia modificable

        // Añade elementos al principio y al final de la lista.
        tareas.addFirst("dom");                            // [dom, lun, mar, mie]
        tareas.addLast("jue");                             // [dom, lun, mar, mie, jue]

        // Muestra el primer y el último elemento, y la lista invertida.
        System.out.println(tareas.getFirst());             // dom
        System.out.println(tareas.getLast());              // jue
        System.out.println(tareas.reversed());             // [jue, mie, mar, lun, dom]
    }
}
