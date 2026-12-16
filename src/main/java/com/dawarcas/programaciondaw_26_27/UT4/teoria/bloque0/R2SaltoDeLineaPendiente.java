package com.dawarcas.programaciondaw_26_27.UT4.teoria.bloque0;

import java.util.Scanner;

/**
 * UT4 · Bloque 0 · Entrada de datos por teclado
 * Recurso 2 · El problema de nextLine() después de nextInt()
 *
 * ESTE PROGRAMA PIDE DATOS: escríbelos en la ventana Output y pulsa Intro.
 *
 * QUÉ VAS A APRENDER
 *   - Por qué, después de leer un número, un nextLine() «se salta» la lectura.
 *   - Dos formas de solucionarlo.
 *
 * QUÉ PASA POR DENTRO
 *   Cuando escribes 19 y pulsas Intro, en la entrada quedan estos caracteres:
 *
 *       1   9   ⏎
 *
 *   nextInt() lee el 19 y se detiene ANTES del Intro (⏎): el Intro se queda
 *   pendiente. Si después se llama a nextLine(), esta lee «hasta el siguiente
 *   Intro»… que es justo el que había quedado: devuelve una línea vacía sin
 *   esperar a que escribas nada.
 *
 *   Les pasa lo mismo a nextDouble(), nextBoolean(), next()… Solo nextLine()
 *   se lleva el Intro consigo.
 *
 * SOLUCIONES
 *   (A) Después del nextInt(), un nextLine() «vacío» que se coma el Intro.
 *   (B) Leerlo todo con nextLine() y convertir el texto en número con
 *       Integer.parseInt o Double.parseDouble.
 *
 * EJEMPLO DE EJECUCIÓN
 *   --- 1. El problema ---
 *   Edad: 19
 *   Nombre completo: Nombre leído: []        ← ¡no deja escribir!
 *   --- 2. Solución A ---
 *   Edad: 19
 *   Nombre completo: Lucía García
 *   …
 *
 * @author José Manuel Martínez
 */
public class R2SaltoDeLineaPendiente {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // =====================================================================
        // 1. EL PROBLEMA
        // =====================================================================
        System.out.println("--- 1. El problema ---");
        System.out.print("Edad: ");
        int edad = sc.nextInt();               // lee 19 y deja el Intro pendiente
        System.out.print("Nombre completo: ");
        String nombre = sc.nextLine();         // se come el Intro pendiente: línea vacía
        // Los corchetes muestran que el texto está vacío.
        System.out.println("Edad leída: " + edad + " · Nombre leído: [" + nombre + "]");
        System.out.println();

        // =====================================================================
        // 2. SOLUCIÓN A: «comerse» el Intro con un nextLine() vacío
        // =====================================================================
        System.out.println("--- 2. Solución A: nextLine() vacío ---");
        System.out.print("Edad: ");
        edad = sc.nextInt();
        sc.nextLine();                         // se come el Intro pendiente y lo descarta
        System.out.print("Nombre completo: ");
        nombre = sc.nextLine();                // ahora sí espera a que escribas
        System.out.println("Edad leída: " + edad + " · Nombre leído: [" + nombre + "]");
        System.out.println();

        // =====================================================================
        // 3. SOLUCIÓN B: leer siempre con nextLine() y convertir
        //    Cada nextLine() se lleva su Intro, así que nunca queda nada pendiente.
        //    Integer.parseInt convierte el texto "19" en el número 19.
        //    Con parseDouble el decimal se escribe con PUNTO (7.5), aunque el
        //    sistema esté en español: no depende de la configuración regional.
        // =====================================================================
        System.out.println("--- 3. Solución B: todo con nextLine() ---");
        System.out.print("Edad: ");
        edad = Integer.parseInt(sc.nextLine());
        System.out.print("Nombre completo: ");
        nombre = sc.nextLine();
        System.out.print("Nota (con punto): ");
        double nota = Double.parseDouble(sc.nextLine());
        System.out.println("Edad leída: " + edad + " · Nombre leído: [" + nombre + "] · Nota: " + nota);

        sc.close();
    }
}

/*
 * PRUEBA TÚ
 *   1. En la parte 1, escribe la edad y el nombre en la MISMA línea:
 *      «19 Lucía García». ¿Qué guarda ahora nombre? ¿Por qué empieza por espacio?
 *   2. Haz un programa que pida el número de unidades (nextInt) y después la
 *      descripción del producto (nextLine) y funcione bien a la primera.
 *   3. En la solución B, escribe «diecinueve» como edad. ¿Qué excepción salta?
 */
