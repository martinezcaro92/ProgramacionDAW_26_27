package com.dawarcas.programaciondaw_26_27.UT3;

/**
 * UT3 · Introducción a estructuras de datos (RA6)
 * Bloque 4 · Enum, List y ArrayList
 * Ejercicio 4.1 · Evaluaciones y módulos (Básico · NetBeans · Visto en clase)
 *
 * ENUNCIADO
 *   1. Clase Enums. Crea enum Evaluacion { PRIMERA, SEGUNDA, TERCERA }.
 *   2. Recórrelo y muestra «1ª evaluación: PRIMERA»… usando ordinal() + 1.
 *   3. Crea enum Modulo con 5 módulos técnicos de 1º DAW.
 *   4. Muestra cuántos módulos hay con values().length.
 *   5. Obtén PROGRAMACION con valueOf y muestra su posición.
 *
 * QUÉ SE PRACTICA
 *   Los tipos enumerados (enum): un conjunto cerrado de constantes con nombre.
 *     values()    devuelve un array con todas las constantes, en orden.
 *     ordinal()   devuelve la posición de una constante, empezando en 0.
 *     valueOf(t)  devuelve la constante cuyo nombre es el texto t.
 *
 * SALIDA ESPERADA
 *   1 evaluacion: PRIMERA
 *   2 evaluacion: SEGUNDA
 *   3 evaluacion: TERCERA
 *   Numero de modulos: 5
 *   El modulo de PROGRAMACION se encuentra en la posicion 0
 *
 * @author José Manuel Martínez
 */
public class Ejercicio41 {

    public static void main(String[] args) {
        // Apartados 1 y 3: los enum se han declarado dentro del main (enum local,
        // permitido desde Java 16). Lo habitual es declararlos fuera del método,
        // dentro de la clase, para poder usarlos desde cualquier parte.
        enum Evaluacion {PRIMERA, SEGUNDA, TERCERA}
        enum Modulo {PROGRAMACION, ENTORNOS_DE_DESARROLLO, SISTEMAS_INFORMATICOS,
                        BASE_DE_DATOS, LENGUAJE_DE_MARCAS}

        // Apartado 2: values() es un array, así que se puede recorrer con for-each.
        // ordinal() empieza en 0; se suma 1 para numerar desde 1.
        for(Evaluacion e : Evaluacion.values()){
            System.out.println((e.ordinal() + 1) + " evaluacion: " + e);
        }

        // Apartado 4: el número de constantes es la longitud del array values().
        System.out.println ("Numero de modulos: " + Modulo.values().length);
        // Apartado 5: valueOf convierte el texto en la constante del enum.
        // El texto debe coincidir exactamente (mayúsculas incluidas).
        Modulo programacion = Modulo.valueOf("PROGRAMACION");
        System.out.println("El modulo de " +programacion + " se encuentra en la "
                + "posicion " + programacion.ordinal());
    }
}
