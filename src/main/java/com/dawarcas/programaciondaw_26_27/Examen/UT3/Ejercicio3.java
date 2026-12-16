package com.dawarcas.programaciondaw_26_27.Examen.UT3;

import java.util.ArrayList;
import java.util.List;

/**
 * UT3 · Introducción a estructuras de datos (RA6) · Prueba práctica 2026-27
 * Ejercicio 3 · Tiempos por vuelta en el circuito de Tercia (4 puntos)
 *
 * ENUNCIADO
 *   El piloto de karting Ramón Arcas anota sus tiempos por vuelta en el
 *   circuito de Tercia y quiere un programa en Java que le dé estadísticas.
 *     Tanda 1 (30/11/26): 1 min 6 s · 1 min 3 s · 1 min 2 s
 *     Tanda 2 (30/11/26): 1 min 5 s · 59 s · 1 min 3 s
 *     Tanda 3 (30/11/26): 58 s · 59 s
 *
 *   a) Definir e inicializar un array unidimensional con todos los tiempos
 *      expresados en segundos (1 minuto = 60 segundos). No se distinguen
 *      tandas: todos los tiempos del día van en el mismo array (0,75 puntos).
 *   b) Imprimir todos los tiempos con un bucle for tradicional invertido: los
 *      primeros datos son los últimos tiempos de la tanda 3 y los últimos, los
 *      primeros de la tanda 1 (0,5 puntos).
 *   c) Calcular e imprimir el tiempo medio por vuelta, sin valores fijos, con
 *      el formato «Tiempo medio por vuelta: XX,YYYY segundos» (0,5 puntos).
 *   d) Calcular e imprimir el tiempo más rápido y el más lento, sin modificar
 *      el orden del array, con el formato «Tiempo más rápido: XX segundos» y
 *      «Tiempo más lento: ZZ segundos» (0,5 puntos).
 *   e) A partir del array, definir una lista dinámica (ArrayList) y rellenarla
 *      con sus tiempos usando un bucle for-each (0,5 puntos).
 *   f) Faltaban dos tiempos: un cuarto tiempo en la tanda 2 de 1 min 1 s y la
 *      primera medición de la tanda 1, de 1 min 10 s. Añadirlos en su
 *      posición de la lista dinámica (0,75 puntos).
 *   g) Indicar el método que dice si la lista está vacía y el que devuelve el
 *      índice de la medición de 1 min 10 s (0,5 puntos).
 *
 * QUÉ SE EVALÚA
 *   Recorridos de un array (for, for invertido y for-each), media, máximo y
 *   mínimo, y el paso a una lista dinámica con sus métodos add, isEmpty e
 *   indexOf. Cada apartado está señalado en el código con su puntuación.
 *
 * @author José Manuel Martínez
 */
public class Ejercicio3 {

    public static void main(String[] args) {

        // Apartado a) (0,75 puntos)
        // Todos los tiempos del día en segundos, sin distinguir tandas:
        // tanda 1 (66, 63, 62), tanda 2 (65, 59, 63) y tanda 3 (58, 59).
        int[] tiempos = {66, 63, 62, 65, 59, 63, 58, 59};

        // Apartado b) (0,5 puntos)
        // for tradicional invertido: del último tiempo de la tanda 3 al primero de la tanda 1.
        // Salida (una línea por tiempo): 59, 58, 63, 59, 65, 62, 63, 66
        for (int i = tiempos.length - 1; i >= 0; i--) {
            System.out.println(tiempos[i] + " segundos");
        }

        // Apartado c) (0,5 puntos)
        // Media dinámica con tiempos.length. El casting a double evita la división entera.
        // Salida: Tiempo medio por vuelta: 61,8750 segundos
        int suma = 0;
        for (int i = 0; i < tiempos.length; i++) {
            suma += tiempos[i];
        }
        double media = (double) suma / tiempos.length;
        System.out.printf("Tiempo medio por vuelta: %.4f segundos%n", media);

        // Apartado d) (0,5 puntos)
        // Mínimo y máximo sin ordenar el array (Arrays.sort cambiaría su orden).
        // Salida:
        //   Tiempo más rápido: 58 segundos
        //   Tiempo más lento: 66 segundos
        int masRapido = tiempos[0];
        int masLento = tiempos[0];
        for (int t : tiempos) {
            masRapido = Math.min(masRapido, t);
            masLento = Math.max(masLento, t);
        }
        System.out.println("Tiempo más rápido: " + masRapido + " segundos");
        System.out.println("Tiempo más lento: " + masLento + " segundos");

        // Apartado e) (0,5 puntos)
        // Lista dinámica rellenada con un for-each. Autoboxing: cada int se guarda como Integer.
        // Salida: [66, 63, 62, 65, 59, 63, 58, 59]
        List<Integer> lista = new ArrayList<>();
        for (int t : tiempos) {
            lista.add(t);
        }
        System.out.println(lista);

        // Apartado f) (0,75 puntos)
        // Cuarto tiempo de la tanda 2 (1 min 1 s = 61 s): va en la posición 6, tras 66, 63, 62, 65, 59, 63.
        // Primera medición de la tanda 1 (1 min 10 s = 70 s): va en la posición 0.
        // Se inserta primero el de la posición mayor para que el índice 6 no se desplace.
        // Salida: [70, 66, 63, 62, 65, 59, 63, 61, 58, 59]
        lista.add(6, 61);
        lista.add(0, 70);
        System.out.println(lista);

        // Apartado g) (0,5 puntos)
        // isEmpty() indica si la lista está vacía; indexOf() devuelve el índice de un elemento.
        // Salida:
        //   ¿Lista vacía? false
        //   Índice de 70 segundos: 0
        System.out.println("¿Lista vacía? " + lista.isEmpty());
        System.out.println("Índice de 70 segundos: " + lista.indexOf(70));
    }
}
