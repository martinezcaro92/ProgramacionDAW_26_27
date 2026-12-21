package com.dawarcas.programaciondaw_26_27.UT3;

import java.util.ArrayList;
import java.util.List;

/**
 * Apartado 1 · Tipo enumerado con los géneros musicales de la playlist.
 * Está declarado fuera de la clase pública, en el mismo fichero. Es válido
 * porque no es public; también se podría declarar dentro de la clase.
 */
enum Genero { POP, ROCK, INDIE, ELECTRONICA}

/**
 * UT3 · Introducción a estructuras de datos (RA6)
 * Bloque 4 · Enum, List y ArrayList
 * Ejercicio 4.6 · Reto: mi playlist (Reto · NetBeans · Visto en clase)
 *
 * ENUNCIADO
 *   1. Clase Playlist. Crea enum Genero { POP, ROCK, INDIE, ELECTRONICA }.
 *   2. Crea List<String> canciones y List<Genero> generos con 5 canciones
 *      inventadas.
 *   3. Muéstralas numeradas: 1. Título (GENERO).
 *   4. Muestra la primera y la última con getFirst() y getLast().
 *   5. Muestra la playlist al revés con reversed().
 *   6. Borra la última canción de las dos listas con removeLast().
 *
 * QUÉ SE PRACTICA
 *   - Dos listas PARALELAS: la posición i de canciones y la posición i de
 *     generos hablan de la misma canción. Hay que modificarlas siempre a la vez.
 *   - Los métodos de Java 21 para listas: getFirst, getLast, reversed y
 *     removeLast.
 *
 * SALIDA ESPERADA
 *   Playlist:
 *   1. Luces de neon(POP)
 *   2. Carretera sin fin(ROCK)
 *   3. Tardes de lluvia(INDIE)
 *   4. Pulso digital(ELECTRONICA)
 *   5. Verano eteno(POP)
 *   Primera: Luces de neon (POP)
 *   Última: Verano eteno (POP)
 *   Playlist al revés:
 *   [Verano eteno, Pulso digital, Tardes de lluvia, Carretera sin fin, Luces de neon]
 *   [POP, ELECTRONICA, INDIE, ROCK, POP]
 *   1. Luces de neon(POP)
 *   2. Carretera sin fin(ROCK)
 *   3. Tardes de lluvia(INDIE)
 *   4. Pulso digital(ELECTRONICA)
 *
 * @author José Manuel Martínez
 */
public class Ejercicio46 {

    public static void main(String[] args) {
        // Apartado 2: dos listas vacías; una guarda textos y la otra, constantes del enum.
        List<String> canciones = new ArrayList<>();
        List<Genero> generos = new ArrayList<>();

        // Cada canción se añade a la vez que su género, para que coincidan las posiciones.
        canciones.add("Luces de neon");
        generos.add(Genero.POP);

        canciones.add("Carretera sin fin");
        generos.add(Genero.ROCK);

        canciones.add("Tardes de lluvia");
        generos.add(Genero.INDIE);

        canciones.add("Pulso digital");
        generos.add(Genero.ELECTRONICA);

        canciones.add("Verano eteno");
        generos.add(Genero.POP);

        System.out.println("Playlist: " );

        // Apartado 3: el mismo índice i sirve para las dos listas.
        for (int i = 0; i< canciones.size(); i++){
            System.out.println((i+1) + ". " + canciones.get(i) + "(" + generos.get(i) + ")");
        }

        // Apartado 4: getFirst() equivale a get(0) y getLast() a get(size() - 1).
        System.out.println("Primera: " + canciones.getFirst() + " (" + generos.getFirst() + ")");
        System.out.println("Última: " + canciones.getLast() + " (" + generos.getLast() + ")");

        // Apartado 5: reversed() devuelve la lista en orden inverso sin modificar la original.
        System.out.println("Playlist al revés: ");
        System.out.println(canciones.reversed());
        System.out.println(generos.reversed());

        // Apartado 6: se borra el último elemento de las DOS listas para que sigan emparejadas.
        canciones.removeLast();
        generos.removeLast();

        // Se vuelve a mostrar la playlist para comprobar que ya solo hay 4 canciones.
        for (int i = 0; i< canciones.size(); i++){
            System.out.println((i+1) + ". " + canciones.get(i) + "(" + generos.get(i) + ")");
        }
    }
}
