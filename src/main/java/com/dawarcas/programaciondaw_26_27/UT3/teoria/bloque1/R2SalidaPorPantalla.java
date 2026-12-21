package com.dawarcas.programaciondaw_26_27.UT3.teoria.bloque1;

import java.util.Locale;

/**
 * UT3 · Bloque 1 · Mi primer programa en Java
 * Recurso 2 · Salida por pantalla: print, println y printf.
 *             Secuencias de escape y concatenación
 *
 * QUÉ VAS A APRENDER
 *   - La diferencia entre print, println y printf.
 *   - Cómo unir textos y valores con el operador + (concatenación) y la
 *     trampa del orden en que se evalúa.
 *   - Las secuencias de escape: \n, \t, \", \\ y \'.
 *   - Los marcadores de printf (%s, %d, %f, %c, %b, %n, %%) y cómo controlar
 *     el ancho y los decimales.
 *
 * RESUMEN
 *   print("x")        escribe y se queda en la misma línea
 *   println("x")      escribe y salta de línea
 *   printf("…", …)    escribe con formato (no salta de línea si no pones %n)
 *
 * CÓMO USARLO
 *   Ejecútalo con Mayús + F6. Cada sección de la salida empieza con === y
 *   corresponde a una sección del código con el mismo número.
 *
 * @author José Manuel Martínez
 */
public class R2SalidaPorPantalla {

    public static void main(String[] args) {

        // =====================================================================
        // 1. print FRENTE A println
        // =====================================================================
        System.out.println("=== 1. print y println ===");
        System.out.print("Uno ");          // sin salto: lo siguiente sale a continuación
        System.out.print("dos ");
        System.out.println("tres");        // escribe y salta de línea
        System.out.println();              // println vacío: solo salta de línea
        System.out.println("Después de una línea en blanco");
        System.out.println();

        // =====================================================================
        // 2. CONCATENACIÓN CON +
        //    Si uno de los dos lados del + es un String, el + UNE en lugar de sumar.
        //    Java evalúa de IZQUIERDA a DERECHA, de dos en dos.
        // =====================================================================
        System.out.println("=== 2. Concatenación ===");
        String modulo = "Programación";
        int horas = 240;
        System.out.println("Módulo: " + modulo + " (" + horas + " h)");

        // La trampa del orden:
        System.out.println(1 + 2 + "3" + 4 + 5);    // 3345
        //   1 + 2   → 3      (dos números: suma)
        //   3 + "3" → "33"   (hay un String: une)
        //   "33" + 4 → "334" y "334" + 5 → "3345"
        System.out.println("Total: " + 10 + 5);     // Total: 105  ¡une, no suma!
        System.out.println("Total: " + (10 + 5));   // Total: 15   los paréntesis van primero
        System.out.println();

        // =====================================================================
        // 3. SECUENCIAS DE ESCAPE
        //    La barra invertida \ dentro de un texto indica un carácter especial.
        // =====================================================================
        System.out.println("=== 3. Secuencias de escape ===");
        System.out.println("Línea 1\nLínea 2");                 // \n  salto de línea
        System.out.println("Nombre\tNota\nAna\t8");              // \t  tabulador
        System.out.println("Ella dijo: \"Hola\"");               // \"  comilla doble
        System.out.println("Ruta: C:\\DAW\\UT3");                // \\  una barra invertida
        System.out.println('\'' + " es una comilla simple");     // \'  comilla simple (en un char)
        System.out.println();

        // =====================================================================
        // 4. printf: SALIDA CON FORMATO
        //    printf("texto con marcadores", valor1, valor2, …)
        //    Cada marcador se sustituye por el valor que le corresponde, en orden.
        //      %s texto        %d entero         %f decimal (6 cifras por defecto)
        //      %c carácter     %b boolean        %n salto de línea      %% el símbolo %
        // =====================================================================
        System.out.println("=== 4. printf: marcadores ===");
        String nombre = "Lucía";
        int edad = 19;
        double nota = 7.456;
        char grupo = 'A';
        boolean repetidor = false;
        System.out.printf("Nombre: %s%n", nombre);
        System.out.printf("Edad: %d años%n", edad);
        System.out.printf("Nota: %f%n", nota);                  // 7,456000
        System.out.printf("Nota: %.2f%n", nota);                // 7,46 (redondea)
        System.out.printf("Grupo: %c · Repite: %b%n", grupo, repetidor);
        System.out.printf("Aprobados: %d%%%n", 85);             // Aprobados: 85%
        System.out.println();

        // =====================================================================
        // 5. printf: ANCHO Y ALINEACIÓN (para hacer tablas)
        //    %10s  texto en 10 posiciones, alineado a la DERECHA
        //    %-10s texto en 10 posiciones, alineado a la IZQUIERDA
        //    %5d   entero en 5 posiciones          %05d  rellena con ceros
        //    %8.2f decimal en 8 posiciones con 2 decimales
        // =====================================================================
        System.out.println("=== 5. printf: tablas alineadas ===");
        System.out.printf("%-12s%6s%n", "Módulo", "Horas");
        System.out.printf("%-12s%6d%n", "Programación", 240);
        System.out.printf("%-12s%6d%n", "Entornos", 90);
        System.out.printf("Expediente: %05d%n", 42);            // 00042
        System.out.printf("[%8.2f]%n", 3.14159);                // [    3,14]
        System.out.println();

        // =====================================================================
        // 6. LA COMA DECIMAL DEPENDE DEL IDIOMA DEL SISTEMA
        //    printf usa la configuración regional: en español muestra 7,46 y en
        //    inglés 7.46. Se puede fijar el idioma como primer argumento.
        //    OJO: println NO aplica formato regional; siempre muestra el punto.
        // =====================================================================
        System.out.println("=== 6. Configuración regional ===");
        System.out.printf(Locale.of("es", "ES"), "España: %.2f%n", nota);   // 7,46
        System.out.printf(Locale.US, "EE. UU.: %.2f%n", nota);             // 7.46
        System.out.println("println: " + nota);                            // 7.456
        System.out.println();

        // =====================================================================
        // 7. EL MISMO FORMATO, GUARDADO EN UN String
        //    String.format y .formatted funcionan igual que printf, pero en lugar
        //    de escribir el resultado lo devuelven para guardarlo en una variable.
        // =====================================================================
        System.out.println("=== 7. String.format y formatted ===");
        String ficha = String.format("%s (%d años)", nombre, edad);
        String media = "Media: %.1f".formatted(nota);
        System.out.println(ficha);
        System.out.println(media);
        System.out.println();

        // =====================================================================
        // 8. BLOQUES DE TEXTO (desde Java 15)
        //    Para textos de varias líneas: se abren y cierran con tres comillas.
        //    Los saltos de línea se respetan tal cual, sin escribir \n.
        // =====================================================================
        System.out.println("=== 8. Bloques de texto ===");
        String menu = """
                1. Nueva partida
                2. Cargar partida
                0. Salir""";
        System.out.println(menu);
    }
}

/*
 * PRUEBA TÚ
 *   1. Sin ejecutarlo, ¿qué muestra System.out.println("A" + 1 + 2)?
 *      ¿Y System.out.println(1 + 2 + "A")? Compruébalo.
 *   2. Muestra con un solo println:   Archivo: "notas.txt"   (con las comillas).
 *   3. Con printf, muestra el precio 19.5 como  Precio:    19,50 €
 *      (el número ocupando 8 posiciones).
 *   4. Haz una tabla de tres alumnos con su nota, con los nombres alineados a la
 *      izquierda y las notas a la derecha con un decimal.
 */
