package com.dawarcas.programaciondaw_26_27.UT4.teoria.bloque2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * UT4 · Bloque 2 · Estructuras repetitivas
 * Recurso 4 · El bucle for-each: arrays, listas y enum
 *
 * QUÉ VAS A APRENDER
 *   - Cómo recorrer arrays, ArrayList, enum y matrices con for-each.
 *   - Qué NO se puede hacer con un for-each.
 *   - Cuándo usar for-each y cuándo el for clásico.
 *
 * LA IDEA CLAVE
 *   for-each significa «para cada elemento de la colección»:
 *
 *       for (Tipo elemento : coleccion) {
 *           … usar elemento …
 *       }
 *
 *   En cada vuelta, la variable toma el valor del siguiente elemento, del
 *   primero al último. No hay índice, ni condición, ni actualización: Java se
 *   encarga de todo. Por eso es más corto y no puede salirse del array.
 *
 *   Se lee de derecha a izquierda: «for (double nota : notas)» = «para cada
 *   nota de notas». El tipo de la variable es el de los elementos.
 *
 * @author José Manuel Martínez
 */
public class R4ForEach {

    enum Modulo { PROGRAMACION, BASES_DE_DATOS, LENGUAJES_DE_MARCAS, SISTEMAS, ENTORNOS }

    public static void main(String[] args) {

        // =====================================================================
        // 1. RECORRER UN ARRAY
        // =====================================================================
        System.out.println("=== 1. Array ===");
        double[] notas = {6.5, 8.0, 4.75, 9.25, 7.0};
        double suma = 0;
        for (double nota : notas) {
            System.out.print(nota + " ");
            suma += nota;
        }
        System.out.printf("→ media %.2f%n", suma / notas.length);
        System.out.println();

        // =====================================================================
        // 2. RECORRER UN ArrayList
        //    Es igual que con un array. Con List<Integer>, la variable puede ser
        //    int: Java hace el unboxing solo (UT3, recurso R3Wrappers).
        // =====================================================================
        System.out.println("=== 2. ArrayList ===");
        List<String> alumnos = new ArrayList<>(List.of("Ana", "Luis", "Eva", "Juan"));
        for (String alumno : alumnos) {
            System.out.println("Hola, " + alumno + " (" + alumno.length() + " letras)");
        }
        List<Integer> puntos = List.of(10, 25, 5);
        int total = 0;
        for (int p : puntos) {
            total += p;
        }
        System.out.println("Total de puntos: " + total);
        System.out.println();

        // =====================================================================
        // 3. RECORRER UN enum Y LOS CARACTERES DE UN TEXTO
        // =====================================================================
        System.out.println("=== 3. enum y caracteres ===");
        for (Modulo m : Modulo.values()) {
            System.out.println((m.ordinal() + 1) + ". " + m);
        }
        // toCharArray() convierte un String en un array de char.
        int vocales = 0;
        for (char c : "programacion".toCharArray()) {
            if ("aeiou".indexOf(c) != -1) {     // ¿está c entre las vocales?
                vocales++;
            }
        }
        System.out.println("«programacion» tiene " + vocales + " vocales");
        System.out.println();

        // =====================================================================
        // 4. RECORRER UNA MATRIZ: for-each anidados
        //    Cada elemento de una matriz es una fila (un array).
        // =====================================================================
        System.out.println("=== 4. Matriz ===");
        int[][] tablero = {{1, 2, 3}, {4, 5, 6}};
        for (int[] fila : tablero) {
            for (int valor : fila) {
                System.out.print(valor + "\t");
            }
            System.out.println();
        }
        System.out.println();

        // =====================================================================
        // 5. LO QUE NO SE PUEDE HACER CON UN for-each
        // =====================================================================
        System.out.println("=== 5. Limitaciones ===");

        // (a) NO MODIFICA EL ARRAY: la variable es una COPIA del valor.
        int[] valores = {1, 2, 3};
        for (int v : valores) {
            v = v * 10;                          // cambia la copia, no el array
        }
        System.out.println("Tras «multiplicar» con for-each: " + Arrays.toString(valores));
        for (int i = 0; i < valores.length; i++) {
            valores[i] = valores[i] * 10;        // con el índice sí se modifica
        }
        System.out.println("Tras multiplicar con for:        " + Arrays.toString(valores));

        // (b) NO HAY ÍNDICE: si se necesita la posición, hay que llevar la cuenta
        //     aparte o usar el for clásico.
        int posicion = 0;
        for (String alumno : alumnos) {
            posicion++;
            System.out.print(posicion + "-" + alumno + " ");
        }
        System.out.println();

        // (c) NO SE PUEDE AÑADIR NI BORRAR de una lista mientras se recorre:
        //       for (String a : alumnos) { if (a.equals("Eva")) alumnos.remove(a); }
        //       → ConcurrentModificationException
        //     Solución: un for clásico recorriendo la lista HACIA ATRÁS (al borrar,
        //     los elementos que se desplazan ya se han revisado).
        for (int i = alumnos.size() - 1; i >= 0; i--) {
            if (alumnos.get(i).length() <= 3) {   // borra los nombres de 3 letras o menos
                alumnos.remove(i);
            }
        }
        System.out.println("Sin nombres cortos: " + alumnos);

        // (d) Siempre recorre del primero al último, de uno en uno: para ir hacia
        //     atrás o de dos en dos, for clásico.
        System.out.println();

        // =====================================================================
        // ¿for-each O for CLÁSICO?
        //   Solo LEER todos los elementos, en orden            → for-each
        //   MODIFICAR elementos, necesitar la posición,
        //   recorrer al revés, de n en n o una parte          → for clásico
        //   Borrar elementos de una lista mientras se recorre  → for hacia atrás
        // =====================================================================
    }
}

/*
 * PRUEBA TÚ
 *   1. Con un for-each, cuenta cuántas notas del array son aprobados.
 *   2. Recorre Modulo.values() y muestra solo los que tienen más de 10 letras
 *      (pista: name().length()).
 *   3. Cuenta las mayúsculas de "Desarrollo de Aplicaciones Web" con for-each y
 *      Character.isUpperCase.
 *   4. Intenta borrar a «Eva» con un for-each. Lee la excepción y corrígelo.
 */
