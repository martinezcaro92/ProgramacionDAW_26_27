package com.dawarcas.programaciondaw_26_27.Examen.UT3;

/**
 * UT3 · Introducción a estructuras de datos (RA6) · Prueba práctica 2026-27
 * Ejercicio 2 · Tráfico de Internet entre tres ciudades (3,5 puntos)
 *
 * ENUNCIADO
 *   El tráfico de Internet entre tres ciudades está almacenado en una matriz
 *   (en Gbps):
 *        0.1   0.5   8.9
 *        7.5   3.6   6.7
 *        4.2   5.5   1.2
 *
 *   a) Definir una variable llamada tráfico e inicializarla con los datos del
 *      cuadro anterior, en una sola sentencia (0,75 puntos).
 *   b) Imprimir la matriz de tráfico usando tabulaciones para separar los
 *      valores de una misma línea (0,75 puntos).
 *   c) Declarar una matriz boolean llamada aux, con las mismas dimensiones que
 *      la anterior, y asignar true a mano, sin evaluar condiciones, en las
 *      celdas con 5 Gbps o más (0,5 puntos).
 *   d) En cada línea, imprimir el tráfico entre dos ciudades, numerándolas
 *      desde 1 (la ciudad 0 no existe). Ejemplo:
 *        ciudad 1 → ciudad 1: 0,1 Gbps                            (0,5 puntos)
 *   e) Imprimir la suma del tráfico total de todos los elementos de la matriz
 *      con printf y el formato «Tráfico total: XX,Y Gbps» (0,5 puntos).
 *   f) Calcular e imprimir la media de manera dinámica, sin valores fijos,
 *      con el formato «Tráfico medio: X,Y Gbps» (0,5 puntos).
 *
 * QUÉ SE EVALÚA
 *   Declarar, recorrer y operar con una matriz (array de dos dimensiones)
 *   usando dos bucles for anidados y length. Cada apartado está señalado en
 *   el código con su puntuación.
 *
 * @author José Manuel Martínez
 */
public class Ejercicio2 {

    public static void main(String[] args) {

        // Apartado a) (0,75 puntos)
        // Declaración e inicialización en una sola sentencia.
        // El identificador se escribe sin tilde (trafico) siguiendo las convenciones de Java.
        double[][] trafico = {
            {0.1, 0.5, 8.9},
            {7.5, 3.6, 6.7},
            {4.2, 5.5, 1.2}
        };

        // Apartado b) (0,75 puntos)
        // Recorrido por filas y columnas, con \t entre los valores de una misma línea.
        for (int i = 0; i < trafico.length; i++) {
            for (int j = 0; j < trafico[i].length; j++) {
                System.out.print(trafico[i][j] + "\t");
            }
            System.out.println();
        }

        // Apartado c) (0,5 puntos)
        // Matriz boolean con las mismas dimensiones; todas sus celdas valen false por defecto.
        // Se asigna true a mano en las celdas con 5 Gbps o más.
        boolean[][] aux = new boolean[trafico.length][trafico[0].length];
        aux[0][2] = true;   // 8.9 Gbps
        aux[1][0] = true;   // 7.5 Gbps
        aux[1][2] = true;   // 6.7 Gbps
        aux[2][1] = true;   // 5.5 Gbps

        // Apartado d) (0,5 puntos)
        // Fila = ciudad de origen y columna = ciudad de destino, numeradas desde 1.
        // printf usa la configuración regional: con el sistema en español muestra 0,1.
        // Primera línea de la salida: ciudad 1 → ciudad 1: 0,1 Gbps
        for (int i = 0; i < trafico.length; i++) {
            for (int j = 0; j < trafico[i].length; j++) {
                System.out.printf("ciudad %d → ciudad %d: %.1f Gbps%n", i + 1, j + 1, trafico[i][j]);
            }
        }

        // Apartado e) (0,5 puntos)
        // Suma de todos los elementos de la matriz. Se cuentan también los elementos para la media.
        // Salida: Tráfico total: 38,2 Gbps
        double total = 0;
        for (int i = 0; i < trafico.length; i++) {
            for (int j = 0; j < trafico[i].length; j++) {
                total += trafico[i][j];
            }
        }
        System.out.printf("Tráfico total: %.1f Gbps%n", total);

        // Apartado f) (0,5 puntos)
        // Media dinámica: se divide entre el número real de elementos, sin el valor fijo 9.
        // Salida: Tráfico medio: 4,2 Gbps
        double media = total / (trafico.length*trafico[0].length);
        System.out.printf("Tráfico medio: %.1f Gbps%n", media);
    }
}
