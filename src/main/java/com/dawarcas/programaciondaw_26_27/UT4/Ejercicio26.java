package com.dawarcas.programaciondaw_26_27.UT4;

/**
 * UT4 · Programación estructurada en Java (RA3)
 * Bloque 2 · Estructuras repetitivas
 * Ejercicio 2.6 · Caza el error con el depurador (Medio · 20 min)
 *
 * ENUNCIADO
 *   El código de partida tiene 4 errores:
 *
 *       int[] notas = {6, 8, 5, 9, 6};
 *       int suma = 0;
 *       int aprobados = 0;
 *       for (int i = 1; i <= notas.length; i++) {
 *           suma += notas[i];
 *           if (notas[i] > 5) {
 *               aprobados++;
 *           }
 *       }
 *       double media = suma / notas.length;
 *       System.out.println("Suma: " + suma);
 *       System.out.println("Media: " + media);
 *       System.out.println("Aprobados: " + aprobados);
 *
 *   - Ejecútalo y lee la excepción.
 *   - Pon un breakpoint en la línea del for y depura con Ctrl + Mayús + F5.
 *   - Avanza con F8 y observa i, suma y aprobados en la ventana Variables.
 *   - Resultado esperado: Suma 34 · Media 6.8 · Aprobados 5
 *
 * SOLUCIÓN: LOS 4 ERRORES
 *   1. El índice empezaba en 1, así que se saltaba la primera nota.
 *      → El índice de un array empieza en 0: int i = 0.
 *   2. Con i <= notas.length se intenta leer notas[5], que no existe.
 *      → ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 5.
 *      → La condición correcta es i < notas.length.
 *   3. Con notas[i] > 5, el 5 no cuenta como aprobado. → notas[i] >= 5.
 *   4. suma / notas.length divide dos int: da 6 en lugar de 6.8 (división
 *      entera). → (double) suma / notas.length.
 *   Los errores 1 y 2 hacen saltar la excepción y por eso se ven enseguida.
 *   Los errores 3 y 4 son LÓGICOS: el programa termina sin avisar, pero el
 *   resultado está mal. Solo se descubren comparando con el resultado esperado.
 *
 * SALIDA ESPERADA (versión corregida)
 *   Suma: 34
 *   Media: 6.8
 *   Aprobados: 5
 *
 * @author José Manuel Martínez
 */
public class Ejercicio26 {

    public static void main(String[] args) {

        int[] notas = {6, 8, 5, 9, 6};
        int suma = 0;           // acumulador
        int aprobados = 0;      // contador

        // Errores 1 y 2 corregidos: de 0 a length - 1.
        for (int i = 0; i < notas.length; i++) {
        //for (int i = 1; i <= notas.length; i++) { // Versión mal del ejercicio
            suma += notas[i];
            // Error 3 corregido.
            if (notas[i] >= 5) { // añadimos el = (quedando >= 5) porque el 5 también es aprobado
                aprobados++;
            }
        }
        // Error 4 corregido: el casting convierte suma en double ANTES de dividir.
        double media = (double) suma / notas.length;

        System.out.println("Suma: " + suma);
        System.out.println("Media: " + media);
        System.out.println("Aprobados: " + aprobados);

    }

}
