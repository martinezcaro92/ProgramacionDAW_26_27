package com.dawarcas.programaciondaw_26_27.UT4;

import java.util.Scanner;

/**
 * UT4 · Programación estructurada en Java (RA3)
 * Bloque 2 · Estructuras repetitivas
 * Ejercicio 2.1 · Tabla de multiplicar (Básico · 10 min)
 *
 * ENUNCIADO
 *   - Pide un número entre 1 y 10; si no es válido, vuelve a pedirlo (do-while).
 *   - Muestra su tabla del 1 al 10 con un for.
 *   - Alinea las columnas con printf("%2d x %2d = %3d%n", …).
 *   Pista: la condición del do-while es la de repetir: n < 1 || n > 10.
 *
 * QUÉ SE PRACTICA
 *   - do-while para VALIDAR un dato: se pide al menos una vez y se repite
 *     mientras sea incorrecto.
 *   - for cuando se sabe cuántas vueltas habrá (10).
 *   - printf con ancho fijo para alinear columnas.
 *
 * EJEMPLO DE EJECUCIÓN
 *   Numero(1-10): 15
 *   Numero(1-10): 7
 *    7 x  1 =   7
 *    7 x  2 =  14
 *   …
 *    7 x 10 =  70
 *
 * @author José Manuel Martínez
 */
public class Ejercicio21 {

    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int opcion;

        // PARTE 1 · Validación con do-while: el cuerpo se ejecuta al menos una vez
        // y se repite MIENTRAS el número NO sea válido (menor que 1 o mayor que 10).
        do {
            System.out.print("Numero(1-10): ");
            opcion = sc.nextInt();
        } while (opcion < 1 || opcion > 10);

        // PARTE 2 · La tabla: i toma los valores 1, 2, …, 10.
        // %2d reserva 2 posiciones y %3d reserva 3: los números quedan alineados.
        for (int i = 1; i<=10; i++){
            System.out.printf("%2d x %2d = %3d%n", opcion, i, (opcion*i));
        }
    }
}
