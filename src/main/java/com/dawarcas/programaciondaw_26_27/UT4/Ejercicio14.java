package com.dawarcas.programaciondaw_26_27.UT4;

import java.util.Scanner;

/**
 * UT4 · Programación estructurada en Java (RA3)
 * Bloque 1 · Estructuras condicionales
 * Ejercicio 1.4 · Días del mes (Medio · 20 min)
 *
 * ENUNCIADO
 *   - Define enum Mes { ENERO, FEBRERO, …, DICIEMBRE }.
 *   - Lee el número de mes (1-12) y el año; valida el mes.
 *   - Obtén la constante con Mes.values()[numero - 1].
 *   - Calcula los días con un switch como expresión sin default.
 *   - Febrero tiene 29 días si el año es bisiesto (ejercicio 1.3).
 *   Pista: agrupa en un mismo case los meses de 30 días y los de 31.
 *
 * SOLUCIÓN DE CLASE
 *   Esta versión usa el switch clásico (case … : con break) agrupando varios
 *   meses en un mismo case. El enunciado pide además practicar el switch como
 *   expresión (con flechas ->), que devuelve directamente el valor:
 *       int dias = switch (mesElegido) {
 *           case ENERO, MARZO, MAYO, JULIO, AGOSTO, OCTUBRE, DICIEMBRE -> 31;
 *           case ABRIL, JUNIO, SEPTIEMBRE, NOVIEMBRE -> 30;
 *           case FEBRERO -> bisiesto ? 29 : 28;
 *       };
 *   Con un enum, el switch como expresión no necesita default si cubre
 *   todas las constantes.
 *
 * EJEMPLO DE EJECUCIÓN
 *   Introduce el número de mes (1-12): 2
 *   Introduce el año: 2024
 *   El mes elegido es: FEBRERO del año: 2024
 *   Los días del FEBRERO son: 29
 *
 * @author José Manuel Martínez
 */
public class Ejercicio14 {

    // Tipo enumerado con los 12 meses, en orden: ENERO tiene ordinal 0.
    enum Mes {ENERO, FEBRERO, MARZO, ABRIL, MAYO, JUNIO, JULIO, AGOSTO,
                SEPTIEMBRE, OCTUBRE, NOVIEMBRE, DICIEMBRE}

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print ("Introduce el número de mes (1-12): ");
        int numero = sc.nextInt();

        System.out.print ("Introduce el año: ");
        int anio = sc.nextInt();

        // Validación del mes: solo se continúa si está entre 1 y 12.
        // (El comentario de la derecha es la condición contraria: mes NO válido.)
        if (numero >= 1 && numero <= 12){ // if (numero < 1 || numero > 12)
            // values() devuelve el array de meses (índices 0 a 11).
            // El usuario cuenta desde 1, por eso se resta 1: el mes 1 es values()[0].
            Mes mesElegido = Mes.values()[numero - 1];

            int dias = 0;
            System.out.println("El mes elegido es: " + mesElegido + " del año: " + anio);

            // Meses agrupados por número de días en un mismo case.
            switch (mesElegido) {
                case ENERO, MARZO, MAYO, JULIO, AGOSTO, OCTUBRE, DICIEMBRE:
                    dias = 31;
                    break;
                case ABRIL, JUNIO, SEPTIEMBRE, NOVIEMBRE:
                    dias = 30;
                    break;
                case FEBRERO:
                    // Regla del bisiesto del ejercicio 1.3 con el operador ternario.
                    dias = ((anio % 4 == 0 && anio % 100 != 0) || (anio % 400 == 0)) ? 29 : 28;
                    break;
                default:
                    // Nunca se llega aquí: todos los meses están en algún case.
                    System.out.println("Error: mes no contemplado");
                    break;
            }

            System.out.println("Los días del " + mesElegido + " son: " + dias);
        } else {
            System.out.println("El numero de mes introducido es inválido");
        }
    }
}
