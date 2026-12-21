package com.dawarcas.programaciondaw_26_27.UT4;

import java.util.Scanner;

/**
 * UT4 · Programación estructurada en Java (RA3)
 * Bloque 2 · Estructuras repetitivas
 * Ejercicio 2.2 · Notas hasta introducir −1 (Medio · 20 min)
 *
 * ENUNCIADO
 *   - Lee notas hasta que el usuario escriba −1 (valor centinela).
 *   - Ignora las notas no válidas mostrando un aviso.
 *   - Al terminar muestra: cuántas notas, la media, la máxima, la mínima y
 *     cuántas están aprobadas.
 *   - Si no se ha introducido ninguna nota, indícalo (¡no dividas entre 0!).
 *   Pista: lee la primera nota antes del while y la siguiente al final del cuerpo.
 *
 * QUÉ SE PRACTICA
 *   - El patrón del VALOR CENTINELA con while: no se sabe cuántas notas habrá.
 *   - Contador, contador condicional, acumulador, máximo y mínimo dentro del
 *     mismo bucle.
 *
 *   ¿Por qué se lee ANTES del while y al FINAL del cuerpo? Así, la condición
 *   se comprueba justo después de cada lectura. Si se leyera al principio del
 *   cuerpo, el −1 se procesaría como una nota más antes de salir.
 *
 * ERRORES TÍPICOS
 *   - Contar el −1 como una nota más.
 *   - Inicializar la mínima a 0: nunca cambiaría. Debe empezar en 10 (el
 *     máximo posible) o en la primera nota válida.
 *   - Calcular la media con suma / contador cuando ambos son int.
 *
 * AMPLIACIÓN
 *   Mostrar también el porcentaje de aprobados.
 *
 * EJEMPLO DE EJECUCIÓN (con el sistema en español, los decimales con coma)
 *   Nota (-1 para terminar): 6,5
 *   Nota (-1 para terminar): 11
 *     Nota no válida, se ignora
 *   Nota (-1 para terminar): 4
 *   Nota (-1 para terminar): 9
 *   Nota (-1 para terminar): -1
 *   Notas leídas: 3
 *   Media: 6,50
 *   Máxima: 9.0 · Mínima: 4.0
 *   Aprobadas: 2
 *
 * @author José Manuel Martínez
 */
public class Ejercicio22 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final double CENTINELA = -1;

        int contador = 0;        // contador: notas válidas leídas
        int aprobados = 0;       // contador condicional: solo las >= 5
        double suma = 0;         // acumulador para la media
        double maxima = 0;       // empieza en el MÍNIMO posible…
        double minima = 10;      // …y la mínima en el MÁXIMO posible

        // PRIMERA LECTURA, antes del bucle.
        System.out.print("Nota (-1 para terminar): ");
        double nota = sc.nextDouble();

        // Se repite MIENTRAS la nota no sea el centinela.
        // Si la primera ya es -1, el bucle no da ninguna vuelta.
        while (nota != CENTINELA) {
            if (nota < 0 || nota > 10) {
                // Apartado 2: aviso y la nota no se cuenta.
                System.out.println("  Nota no válida, se ignora");
            } else {
                contador++;
                suma += nota;
                if (nota >= 5) {
                    aprobados++;
                }
                if (nota > maxima) {
                    maxima = nota;
                }
                if (nota < minima) {
                    minima = nota;
                }
            }
            // SIGUIENTE LECTURA, al final del cuerpo: la condición del while la
            // comprueba antes de procesarla.
            System.out.print("Nota (-1 para terminar): ");
            nota = sc.nextDouble();
        }

        // Apartados 3 y 4: si no hay notas, no se calcula la media
        // (suma / 0 daría NaN, «no es un número»).
        if (contador == 0) {
            System.out.println("No se ha introducido ninguna nota");
        } else {
            System.out.println("Notas leídas: " + contador);
            System.out.printf("Media: %.2f%n", suma / contador);
            System.out.println("Máxima: " + maxima + " · Mínima: " + minima);
            System.out.println("Aprobadas: " + aprobados);
        }
    }
}
