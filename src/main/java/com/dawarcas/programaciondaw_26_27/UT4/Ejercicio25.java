package com.dawarcas.programaciondaw_26_27.UT4;

import java.util.Scanner;
import java.util.Random;

/**
 * UT4 · Programación estructurada en Java (RA3)
 * Bloque 2 · Estructuras repetitivas
 * Ejercicio 2.5 · Adivina el número (Medio · 20 min)
 *
 * ENUNCIADO
 *   - El programa elige un número del 1 al 100: new Random().nextInt(1, 101)
 *   - El usuario intenta adivinarlo; tras cada intento se indica MAYOR o MENOR.
 *   - Máximo 7 intentos: usa un do-while con dos condiciones.
 *   - Al final, muestra en cuántos intentos se ha acertado o cuál era el número.
 *   Pista: Random se estudia en el bloque 3; de momento basta con esta línea y
 *   su import java.util.Random.
 *
 * QUÉ SE PRACTICA
 *   - Un do-while con DOS condiciones de repetición unidas con && : el bucle
 *     sigue solo si quedan intentos Y todavía no se ha acertado.
 *   - Un CONTADOR (contador) y una BANDERA (acertado).
 *
 * EJEMPLO DE EJECUCIÓN (el número secreto cambia cada vez)
 *   He pensado un número del 1 al 100
 *   Tienes 7 intentos.
 *   Intento 1: 50
 *   El numero que buscas es MENOR
 *   Intento 2: 25
 *   Correcto. Lo has adivinado en 2 intentos
 *
 * @author José Manuel Martínez
 */
public class Ejercicio25 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // nextInt(1, 101) genera un entero entre 1 (incluido) y 101 (excluido).
        int numeroAleatorio = new Random().nextInt(1, 101);

        System.out.println("He pensado un número del 1 al 100");
        System.out.println("Tienes 7 intentos.");

        int contador = 0;           // CONTADOR de intentos
        int num;                    // número que escribe el usuario
        boolean acertado = false;   // BANDERA: pasa a true al acertar

        do {
            // Cada vuelta del bucle es un intento.
            contador++;
            System.out.print("Intento " + contador + ": ");
            num = sc.nextInt();

            // Se compara con el número secreto y se da una pista.
            if (num == numeroAleatorio)
            {
                acertado = true;
            } else if (num < numeroAleatorio) {
                System.out.println("El numero que buscas es MAYOR");
            } else {
                System.out.println("El numero que buscas es MENOR");
            }
        // Se repite MIENTRAS no se haya agotado el límite Y no se haya acertado.
        // Para pensar: después del 7.º intento fallido contador vale 7, y 7 <= 7
        // es true, así que se pide un 8.º intento. ¿Qué operador hay que usar
        // para que sean exactamente 7? (La bandera acertado también podría usarse
        // aquí en lugar de num != numeroAleatorio.)
        } while (contador <= 7 && num != numeroAleatorio);

        // Al salir del bucle hay dos posibilidades: se acertó o se agotaron los intentos.
        if (num == numeroAleatorio) {
            System.out.println("Correcto. Lo has adivinado en " + contador + " intentos");
        } else {
            System.out.println("No has adivinado el numero. El numero era: " + numeroAleatorio);
        }
    }
}
