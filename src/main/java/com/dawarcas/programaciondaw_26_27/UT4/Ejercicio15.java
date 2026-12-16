package com.dawarcas.programaciondaw_26_27.UT4;

import java.util.Scanner;

/**
 * UT4 · Programación estructurada en Java (RA3)
 * Bloque 1 · Estructuras condicionales
 * Ejercicio 1.5 · Calculadora con switch como expresión (Medio · 20 min)
 *
 * ENUNCIADO
 *   - Lee dos números decimales y un operador char: + - * / %
 *   - Calcula el resultado con un switch como expresión que devuelva un double.
 *   - Acepta también x como multiplicación (dos etiquetas en el mismo case).
 *   - En / y %, si el divisor es 0 muestra un error; usa un bloque con yield.
 *   - Muestra el resultado con 2 decimales usando printf.
 *   Pista: lee el operador con sc.next().charAt(0) y usa Double.NaN para
 *   marcar «sin resultado».
 *
 * SOLUCIÓN DE CLASE
 *   Esta versión usa el switch clásico (case … : con break) y guarda el
 *   resultado en una variable declarada antes del switch. Con el switch como
 *   expresión, cada case devuelve su valor y el de la división quedaría así:
 *       case '/' -> {
 *           if (b == 0) { System.out.println("Error…"); yield Double.NaN; }
 *           yield a / b;
 *       }
 *
 * EJEMPLO DE EJECUCIÓN
 *   El primer numero: 7
 *   Operador (+ - * / %): x
 *   El segundo numero: 3
 *   7,00 x 3,00 = 21,00
 *
 * @author José Manuel Martínez
 */
public class Ejercicio15 {

    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);

        System.out.print("El primer numero: ");
        double a = sc.nextDouble();
        System.out.print("Operador (+ - * / %): ");
        // Scanner no tiene nextChar(): se lee una palabra con next() y se toma
        // su primer carácter con charAt(0).
        char op = sc.next().charAt(0);

        System.out.print("El segundo numero: ");
        double b = sc.nextDouble();

        // La variable donde se almacena el resultado se declara fuera del switch
        // para poder mostrarla después con printf.
        double resultado = 0;
        switch (op) {
            case '+':
                resultado = a + b;
                break;
            case '-':
                resultado = a - b;
                break;
            // Dos etiquetas en el mismo case: '*' y 'x' hacen lo mismo.
            case '*', 'x':
                resultado = a * b;
                break;
            case '/':
                // No se puede dividir entre 0: se comprueba antes de operar.
                if (b == 0) {
                    System.out.println("Error: El divisor no puede ser 0");
                } else {
                    resultado = a / b;
                }
                break;

            case '%':
                if (b == 0) {
                    System.out.println("Error: El divisor no puede ser 0");
                } else {
                    resultado = a % b;
                }
                break;
            default:
                // Cualquier otro carácter que no sea un operador conocido.
                System.out.println("Operacion no contemplada");
                break;
        }
        // %.2f muestra 2 decimales y %c muestra un carácter (el operador).
        // Para mejorar: si hubo un error (divisor 0 u operador desconocido), esta
        // línea se muestra igualmente con resultado 0,00. Por eso el enunciado
        // propone marcar esos casos con Double.NaN y no mostrar la operación.
        System.out.printf("%.2f %c %.2f = %.2f%n", a, op, b, resultado);
    }
}
