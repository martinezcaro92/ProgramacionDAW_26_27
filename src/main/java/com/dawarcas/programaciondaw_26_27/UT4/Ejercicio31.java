package com.dawarcas.programaciondaw_26_27.UT4;

import java.util.Scanner;

/**
 * UT4 · Programación estructurada en Java (RA3)
 * Bloque 3 · Funciones propias de Java (la API)
 * Ejercicio 3.1 · Calculadora geométrica con Math (Básico · 15 min)
 *
 * ENUNCIADO
 *   a) Lee un radio y muestra el área (Math.PI, Math.pow) y la longitud de la
 *      circunferencia.
 *   b) Lee dos catetos y calcula la hipotenusa con Math.sqrt.
 *   c) ¿Cuántas baldosas hacen falta para una habitación? Redondea hacia
 *      arriba con Math.ceil.
 *   Muestra los decimales de dos formas: Math.round(x * 100) / 100.0 y
 *   printf("%.2f").
 *   Pista: Math.ceil devuelve un double: conviértelo con (int) para mostrar
 *   un número entero de baldosas.
 *
 * QUÉ SE PRACTICA
 *   La clase Math (no hace falta importarla: está en java.lang):
 *     Math.PI          el número π
 *     Math.pow(x, n)   x elevado a n
 *     Math.sqrt(x)     raíz cuadrada
 *     Math.ceil(x)     redondea hacia ARRIBA (34,2 → 35,0)
 *     Math.round(x)    redondea al entero más cercano (34,2 → 34)
 *
 * PARA MEJORAR
 *   El enunciado pide mostrar los decimales de dos formas y esta versión solo
 *   usa printf. Para la otra, en el apartado a) se puede añadir:
 *       System.out.println("Area: " + Math.round(area * 100) / 100.0);
 *   Se multiplica por 100, se redondea y se divide entre 100.0 (con .0: si se
 *   divide entre 100, la división es entera y se pierden los decimales).
 *   Observa que println muestra punto (19.63) y printf, coma (19,63).
 *
 * EJEMPLO DE EJECUCIÓN (con el sistema en español, los decimales con coma)
 *   Radio del circulo: 2,5
 *   Area: 19,63
 *   Longitud: 15,71
 *   Cateto a: 3
 *   Cateto b: 4
 *   Hipotenusa: 5,00
 *   Superficie habitación (m2): 12,6
 *   Superficie baldosa (m2): 0,36
 *   Necesitas 35 baldosas
 *
 * @author José Manuel Martínez
 */
public class Ejercicio31 {

    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);

        // Apartado a) Círculo: área = π · r²   y   longitud = 2 · π · r
        System.out.print("Radio del circulo: ");
        double radio = sc.nextDouble();

        double area = Math.PI * Math.pow(radio, 2);
        double longitud = 2 * Math.PI * radio;

        System.out.printf("Area: %.2f%n", area);
        System.out.printf("Longitud: %.2f%n", longitud);

        //Apartado b) Teorema de Pitágoras: hipotenusa = √(a² + b²)
        System.out.print("Cateto a: ");
        double catetoA = sc.nextDouble();

        System.out.print("Cateto b: ");
        double catetoB = sc.nextDouble();

        double hipotenusa = Math.sqrt(Math.pow(catetoA,2)+Math.pow(catetoB, 2));
        System.out.printf("Hipotenusa: %.2f%n",hipotenusa);

        //Apartado c) Baldosas: no se puede comprar media baldosa, así que se
        // redondea siempre hacia ARRIBA con Math.ceil (12,6 / 0,36 = 35,0;
        // si saliera 34,2 harían falta 35). Con Math.round, 34,2 daría 34 y
        // faltaría una. Math.ceil devuelve un double: el (int) quita el ",0".

        System.out.print("Superficie habitación (m2): ");
        double supHabitacion = sc.nextDouble();

        System.out.print("Superficie baldosa (m2): ");
        double supBaldosa = sc.nextDouble();

        int numBaldosas = (int) Math.ceil(supHabitacion/supBaldosa);
        System.out.println("Necesitas " + numBaldosas + " baldosas");
    }

}
