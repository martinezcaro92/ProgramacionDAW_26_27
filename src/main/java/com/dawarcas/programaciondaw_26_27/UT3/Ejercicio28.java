package com.dawarcas.programaciondaw_26_27.UT3;

/**
 * UT3 · Introducción a estructuras de datos (RA6)
 * Bloque 2 · Tipos de datos primitivos
 * Ejercicio 2.8 · De Celsius a Fahrenheit (Básico · NetBeans · Nuevo)
 *
 * ENUNCIADO
 *   Crea la clase Temperatura. Con double celsius = 36.6; calcula los grados
 *   Fahrenheit con la fórmula F = C × 9 / 5 + 32.
 *     1. Muestra el resultado con 2 decimales: 36,6 ºC = 97,88 ºF.
 *     2. Muestra también el valor sin decimales usando un casting a int.
 *     3. Muestra el resultado de 9 / 5 y de 9.0 / 5. ¿Por qué son distintos?
 *
 * SOLUCIÓN
 *   Apartado 3: 9 / 5 da 1 porque los dos operandos son int y Java hace una
 *   división entera (descarta los decimales). 9.0 / 5 da 1.8 porque uno de los
 *   operandos es double y el resultado también lo es.
 *   En la fórmula no hay problema: celsius es double, así que celsius * 9 ya
 *   es double antes de dividir entre 5.
 *
 * SALIDA ESPERADA
 *   Celsius: 36,60 ºC | Farenheit: 97,88 ºF
 *   97
 *   1
 *   1.8
 *
 * @author José Manuel Martínez
 */
// El enunciado pide que la clase se llame Temperatura. Aquí se llama Ejercicio28
// para seguir la numeración del repositorio; el nombre de la clase y el del
// fichero deben coincidir siempre.
//public class Temperatura {
public class Ejercicio28 {
    public static void main(String[] args) {
        double celsius = 36.6;
        // Fórmula F = C × 9 / 5 + 32. Se evalúa de izquierda a derecha:
        // (36.6 * 9) / 5 + 32 = 97.88
        double farenheit = celsius * 9 / 5 + 32;

        // Apartado 1: los dos valores con 2 decimales (%.2f).
        System.out.printf("Celsius: %.2f ºC | Farenheit: %.2f ºF %n", celsius, farenheit);
        // Apartado 2: el casting a int corta los decimales, no redondea (97.88 → 97).
        System.out.println((int)farenheit);
        // Apartado 3: división entera frente a división con decimales.
        System.out.println(9/5);      // 1
        System.out.println(9.0/5);    // 1.8
        // Cuando los dos operandos (numerador y denominador) son enteros, el
        // resultado de la operación es entero. Si uno de los operandos es double,
        // el resultado es de tipo double (conserva los decimales).
    }
}
