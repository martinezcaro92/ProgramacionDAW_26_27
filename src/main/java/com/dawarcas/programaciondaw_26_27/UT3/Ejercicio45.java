package com.dawarcas.programaciondaw_26_27.UT3;

import java.util.ArrayList;
import java.util.List;

/**
 * UT3 · Introducción a estructuras de datos (RA6)
 * Bloque 4 · Enum, List y ArrayList
 * Ejercicio 4.5 · ¿Por qué falla? (Medio · Papel + NetBeans · Visto en clase)
 *
 * ENUNCIADO
 *   List<String> dias =
 *       List.of("lunes", "martes", "miércoles");
 *   dias.add("jueves");
 *   System.out.println(dias);
 *
 *   1. ¿Compila este código?
 *   2. ¿Qué ocurre al ejecutarlo? Anota el nombre de la excepción.
 *   3. Corrígelo para que muestre los cuatro días.
 *
 * SOLUCIÓN
 *   Apartado 1: sí compila; el error no se detecta hasta ejecutarlo.
 *   Apartado 2: el programa se detiene con UnsupportedOperationException,
 *     porque List.of crea una lista inmutable (no se puede modificar).
 *   Apartado 3: se copia la lista en un ArrayList, que sí es modificable.
 *
 * SALIDA ESPERADA
 *   [lunes, martes, miércoles, jueves]
 *
 * @author José Manuel Martínez
 */
public class Ejercicio45 {

    public static void main(String[] args) {
        // Lista inmutable creada con List.of: sirve para leer, no para añadir.
        List<String> diasAux = List.of("lunes", "martes", "miércoles");
        // Apartado 3: copia modificable de la lista anterior.
        List<String> dias = new ArrayList<>(diasAux);   // esta linea corrige el error del ejercicio
        // Ahora add funciona. Con diasAux.add("jueves") saltaría la excepción.
        dias.add("jueves");
        System.out.println(dias);
    }
}
