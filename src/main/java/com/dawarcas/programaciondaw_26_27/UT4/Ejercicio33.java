package com.dawarcas.programaciondaw_26_27.UT4;

import java.util.Scanner;

/**
 * UT4 · Programación estructurada en Java (RA3)
 * Bloque 3 · Funciones propias de Java (la API)
 * Ejercicio 3.3 · Palíndromos y vocales (Medio · 20 min)
 *
 * ENUNCIADO
 *   - Lee una frase y normalízala: minúsculas y sin tildes (toLowerCase, replace).
 *   - Quédate solo con letras y dígitos usando un StringBuilder y
 *     Character.isLetterOrDigit.
 *   - Invierte el texto con reverse() y compáralo con equals.
 *   - Cuenta las vocales con "aeiou".indexOf(c) >= 0.
 *   - Prueba: «Dábale arroz a la zorra el abad».
 *   Pista: new StringBuilder(texto).reverse().toString() invierte un texto en
 *   una línea.
 *
 * QUÉ SE PRACTICA
 *   - Métodos de String: toLowerCase, replace, charAt, indexOf, equals.
 *   - StringBuilder: un texto que SÍ se puede modificar (los String no):
 *     append() añade al final y reverse() le da la vuelta.
 *   - Recorrer un texto carácter a carácter con un for.
 *
 * ¿QUÉ ES UN PALÍNDROMO?
 *   Un texto que se lee igual de izquierda a derecha que de derecha a
 *   izquierda, sin contar espacios, signos, mayúsculas ni tildes:
 *     «Dábale arroz a la zorra el abad» → dabalearrozalazorraelabad
 *
 * ERRORES TÍPICOS
 *   - Comparar con == en vez de equals.
 *   - No quitar las tildes: «Dábale» y «abad» no coincidirían.
 *   - Olvidar toString() y comparar un StringBuilder con un String (equals
 *     daría false siempre, porque son de clases distintas).
 *
 * AMPLIACIÓN
 *   Contar también consonantes, espacios y signos de puntuación.
 *
 * EJEMPLO DE EJECUCIÓN
 *   Escribe una frase: Dábale arroz a la zorra el abad
 *   Texto normalizado: dabalearrozalazorraelabad
 *   ¿Palíndromo? Sí
 *   Vocales: 12
 *
 * @author José Manuel Martínez
 */
public class Ejercicio33 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Escribe una frase: ");
        String frase = sc.nextLine();

        // Apartado 1 · NORMALIZAR: todo en minúsculas y vocales sin tilde.
        // Cada replace devuelve un String nuevo, por eso se pueden encadenar.
        String texto = frase.toLowerCase()
                .replace('á', 'a').replace('é', 'e').replace('í', 'i')
                .replace('ó', 'o').replace('ú', 'u').replace('ü', 'u');

        // Apartados 2 y 4 · LIMPIAR Y CONTAR en el mismo recorrido.
        StringBuilder limpio = new StringBuilder();
        int vocales = 0;
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            // Solo se guardan letras y dígitos: espacios y signos se descartan.
            if (Character.isLetterOrDigit(c)) {
                limpio.append(c);
            }
            // indexOf devuelve la posición de c en "aeiou", o -1 si no está.
            if ("aeiou".indexOf(c) >= 0) {
                vocales++;
            }
        }

        // Apartado 3 · COMPARAR con su inverso (dos String: con equals).
        String normal = limpio.toString();
        String invertido = new StringBuilder(normal).reverse().toString();

        System.out.println("Texto normalizado: " + normal);
        System.out.println("¿Palíndromo? " + (normal.equals(invertido) ? "Sí" : "No"));
        System.out.println("Vocales: " + vocales);
    }
}
