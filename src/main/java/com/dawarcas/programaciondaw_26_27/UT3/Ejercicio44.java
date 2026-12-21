package com.dawarcas.programaciondaw_26_27.UT3;

import java.util.ArrayList;
import java.util.List;

/**
 * UT3 · Introducción a estructuras de datos (RA6)
 * Bloque 4 · Enum, List y ArrayList
 * Ejercicio 4.4 · Del array al ArrayList (Medio · NetBeans · Visto en clase)
 *
 * ENUNCIADO
 *   1. Clase NotasLista. Reescribe el ejercicio 3.2 usando una List<Double>.
 *   2. Añade dos notas más: 5.5 y 8.5.
 *   3. Calcula la media con un for-each.
 *   4. Muestra la lista, el número de notas y la media.
 *   5. Anota qué has tenido que cambiar respecto al array.
 *
 * SOLUCIÓN
 *   Apartado 5, cambios respecto al array del ejercicio 3.2:
 *     - double[] pasa a List<Double>: en las listas el tipo va con la clase
 *       envoltorio (Double, Integer…), no con el primitivo.
 *     - notas.length pasa a notas.size().
 *     - Un array tiene tamaño fijo; a la lista se le pueden añadir notas con add.
 *     - La lista se puede mostrar directamente con println.
 *
 * SALIDA ESPERADA
 *   La lista es: [6.5, 8.0, 4.75, 9.25, 7.0, 5.5, 8.5]
 *   El numero de elementos de la lista: 7
 *   La media obtenida es: 7,071
 *   La media obtenida es: 7,071429
 *
 * @author José Manuel Martínez
 */
public class Ejercicio44 {

    public static void main(String[] args) {
        // Apartado 1: List.of crea una lista con las notas del 3.2, pero es
        // INMUTABLE (no admite add). Por eso se copia en un ArrayList modificable.
        List<Double> notasAux = List.of(6.5, 8.0, 4.75, 9.25, 7.0);
        List<Double> notas = new ArrayList<>(notasAux);

        // Apartado 2: add añade al final de la lista.
        notas.add(5.5);  // También nos valdría un método .addLast(5.5)
        notas.add(8.5);

        // Apartado 3: for-each con acumulador, igual que con un array.
        double suma = 0;
        for(double n : notas){
            suma = suma + n;
        }

        // Apartado 4: size() hace el papel de length.
        double media = suma / notas.size();
        System.out.println("La lista es: " + notas);
        System.out.println("El numero de elementos de la lista: " + notas.size());
        // Dos formatos para comparar: %.3f muestra 3 decimales y %f, 6 por defecto.
        System.out.printf("La media obtenida es: %.3f %n", media);
        System.out.printf("La media obtenida es: %f %n", media);
    }
}
