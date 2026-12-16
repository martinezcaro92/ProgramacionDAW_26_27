package com.dawarcas.programaciondaw_26_27.UT3;

import java.util.ArrayList;
import java.util.List;

/**
 * UT3 · Introducción a estructuras de datos (RA6)
 * Bloque 4 · Enum, List y ArrayList
 * Ejercicio 4.2 · La lista de la compra (Básico · NetBeans · Visto en clase)
 *
 * ENUNCIADO
 *   1. Clase Compra2. Crea una List<String> y añade: pan, leche, huevos,
 *      tomates y arroz.
 *   2. Muestra la lista.
 *   3. Borra "huevos" (por valor) y cambia "pan" por "pan integral".
 *   4. Inserta "café" en la posición 1 y vuelve a mostrarla.
 *   5. Muestra el tamaño, si contiene "leche" y la posición de "arroz".
 *
 * QUÉ SE PRACTICA
 *   Los métodos básicos de una lista dinámica (ArrayList):
 *     add(x)        añade al final           add(i, x)  inserta en la posición i
 *     remove(x)     borra el elemento x      set(i, x)  sustituye la posición i
 *     indexOf(x)    posición de x            contains(x) ¿está x?
 *     size()        número de elementos
 *
 * SALIDA ESPERADA
 *   [pan, leche, huevos, tomate, arroz]
 *   [pan integral, leche, tomate, arroz]
 *   [pan integral, cafe, leche, tomate, arroz]
 *   Tamaño de la compra: 5
 *   ¿Contine leche?true
 *   La posición de arroz es: 4
 *
 * @author José Manuel Martínez
 */
public class Ejercicio42 {

    public static void main(String[] args) {
        // Apartado 1: la lista empieza vacía y crece con cada add.
        List<String> compra = new ArrayList<>();
        compra.add("pan");
        compra.add("leche");
        compra.add("huevos");
        compra.add("tomate");
        compra.add("arroz");

        // Apartado 2: a diferencia de un array, una lista sí se puede mostrar con println.
        System.out.println(compra);

        // Apartado 3: remove con un texto borra ese elemento (por valor).
        compra.remove("huevos");
        // set necesita la posición: se busca con indexOf("pan") y se sustituye.
        compra.set(compra.indexOf("pan"), "pan integral");
        System.out.println(compra);

        // Apartado 4: add con posición inserta y desplaza los demás a la derecha.
        compra.add(1, "cafe");
        System.out.println(compra);

        // Apartado 5
        System.out.println("Tamaño de la compra: " + compra.size());
        System.out.println("¿Contine leche?" + compra.contains("leche"));
        System.out.println("La posición de arroz es: " + compra.indexOf("arroz"));
    }
}
