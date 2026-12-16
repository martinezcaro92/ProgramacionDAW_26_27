package com.dawarcas.programaciondaw_26_27.Examen.UT3;

/**
 * UT3 · Introducción a estructuras de datos (RA6) · Prueba práctica 2026-27
 * Ejercicio 1 · Municipios del Valle del Guadalentín (1 punto)
 *
 * ENUNCIADO
 *   a) Defina una estructura enum con las ciudades del Valle del Guadalentín
 *      (LORCA, TOTANA, ALHAMA DE MURCIA y PUERTO LUMBRERAS) (0,25 puntos).
 *   b) Muestre el índice de la posición que ocupa, dentro de la estructura
 *      definida en el apartado anterior, la ciudad de Totana (0,25 puntos).
 *   c) Recorra, utilizando una estructura repetitiva for-each, los elementos
 *      de un array unidimensional obtenidos a partir de la estructura definida
 *      en el primer apartado e imprima sus elementos con el siguiente formato
 *      (0,5 puntos):
 *        1. Lorca
 *        2. …
 *
 * QUÉ SE EVALÚA
 *   Declarar un enum y usar sus métodos values(), ordinal() y name().
 *   Cada apartado está señalado en el código con su puntuación.
 *
 * @author José Manuel Martínez
 */
public class Ejercicio1 {

    // Apartado a) (0,25 puntos)
    // Tipo enumerado con las constantes en mayúsculas y en el orden del enunciado.
    // Los nombres compuestos se separan con guion bajo.
    enum Ciudad {
        LORCA, TOTANA, ALHAMA_DE_MURCIA, PUERTO_LUMBRERAS
    }

    public static void main(String[] args) {

        // Apartado b) (0,25 puntos)
        // ordinal() devuelve la posición de la constante empezando en 0.
        // Salida: Índice de TOTANA: 1
        System.out.println("Índice de TOTANA: " + Ciudad.TOTANA.ordinal());

        // Apartado c) (0,5 puntos)
        // values() devuelve un array unidimensional con todas las constantes.
        // La numeración empieza en 1, por eso se suma 1 a ordinal().
        // name() devuelve el nombre tal y como se declaró (en mayúsculas).
        // Salida:
        //   1. LORCA
        //   2. TOTANA
        //   3. ALHAMA_DE_MURCIA
        //   4. PUERTO_LUMBRERAS
        Ciudad[] ciudades = Ciudad.values();
        for (Ciudad c : ciudades) {
            System.out.println((c.ordinal() + 1) + ". " + c.name());
        }
    }
}
