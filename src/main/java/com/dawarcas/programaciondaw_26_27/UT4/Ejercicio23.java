package com.dawarcas.programaciondaw_26_27.UT4;
import java.util.Scanner;

/**
 * UT4 · Programación estructurada en Java (RA3)
 * Bloque 2 · Estructuras repetitivas
 * Ejercicio 2.3 · ¿Es primo? (Medio · 20 min)
 *
 * ENUNCIADO
 *   - Parte 1: lee un número e indica si es primo usando una bandera boolean
 *     y break al encontrar un divisor.
 *   - Parte 2: muestra todos los primos hasta 100 con bucles anidados y
 *     cuántos hay.
 *   - Optimización: basta con probar divisores mientras d * d <= n.
 *   Pista: 0 y 1 no son primos: inicializa la bandera con n > 1.
 *
 * SOLUCIÓN DE CLASE
 *   Este fichero resuelve la parte 1. Para completar el ejercicio:
 *   - Inicializa la bandera con boolean primo = num > 1; así 0 y 1 no salen
 *     como primos (con true, el bucle no da ninguna vuelta y dice que lo son).
 *   - Prueba la optimización cambiando la condición del for por i * i <= num.
 *   - Parte 2: mete este algoritmo dentro de otro for que recorra los números
 *     del 2 al 100 y cuenta los primos (deben salir 25).
 *
 * EJEMPLO DE EJECUCIÓN
 *   Introduce un numero: 91
 *   91 es divisible entre 7
 *   No es primo
 *
 * @author José Manuel Martínez
 */
public class Ejercicio23 {

    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("Introduce un numero: ");
        int num = sc.nextInt();

        // BANDERA: suponemos que es primo hasta que encontremos un divisor.
        boolean primo = true;

        // Se prueban los posibles divisores desde 2 hasta num - 1.
        for (int i=2; i<num; i++) // condición podría ser también i <= num-1
        {
            if (num % i == 0) {
                // Hemos encontrado un divisor: ya sabemos que NO es primo.
                primo = false;
                System.out.println(num + " es divisible entre " + i);
                // break sale del bucle: no hace falta seguir probando divisores.
                break;
            }
        }

        // Al salir del bucle, la bandera indica el resultado.
        System.out.println(primo ? "Es primo" : "No es primo");
    }
}
