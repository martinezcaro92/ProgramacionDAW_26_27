package com.dawarcas.programaciondaw_26_27.UT4;
import java.util.Scanner;

/**
 * UT4 · Programación estructurada en Java (RA3)
 * Bloque 1 · Estructuras condicionales
 * Ejercicio 1.3 · Año bisiesto (Básico · 10 min)
 *
 * ENUNCIADO
 *   - Un año es bisiesto si es divisible entre 4 y no entre 100, o si es
 *     divisible entre 400.
 *   - Lee un año y guarda el resultado en una variable boolean bisiesto.
 *   - Escribe la condición en una sola expresión con &&, || y %.
 *   - Comprueba: 2024 sí · 2026 no · 1900 no · 2000 sí.
 *   Pista: «divisible entre 4» en Java es anio % 4 == 0.
 *
 * QUÉ SE PRACTICA
 *   - Traducir una regla escrita en español a una expresión lógica.
 *   - Guardar el resultado de una condición en una variable boolean.
 *
 * EJEMPLO DE EJECUCIÓN
 *   Introduce un anio: 1900
 *   El anio 1900 NO es bisiesto
 *
 * @author José Manuel Martínez
 */
public class Ejercicio13 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce un anio: ");
        int anio = sc.nextInt();

        // La regla del enunciado, parte a parte:
        //   anio % 4 == 0      → divisible entre 4
        //   anio % 100 != 0    → y NO divisible entre 100     (&& = Y)
        //   anio % 400 == 0    → o divisible entre 400        (|| = O)
        // El resultado (true o false) se guarda en la variable boolean.
        boolean bisiesto = ((anio%4 == 0 && anio%100 != 0) || (anio%400==0));

        // No hace falta escribir bisiesto == true: la variable ya es la condición.
        if (bisiesto)
        {
            // Entra en esta parte del if si la variable bisiesto toma
            // el valor true
            System.out.println("El anio " + anio + " SI es bisiesto");
        } else {
            // Entra en esta parte del if si la variable bisiesto toma
            // el valor false
            System.out.println("El anio " + anio + " NO es bisiesto");
        }
    }
}
