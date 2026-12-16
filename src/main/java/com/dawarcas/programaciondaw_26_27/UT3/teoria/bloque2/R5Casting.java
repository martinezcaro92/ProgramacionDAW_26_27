package com.dawarcas.programaciondaw_26_27.UT3.teoria.bloque2;

/**
 * UT3 · Bloque 2 · Tipos de datos primitivos
 * Recurso 5 · Casting implícito y explícito
 *
 * QUÉ VAS A APRENDER
 *   - Cuándo Java convierte un tipo en otro automáticamente (implícito).
 *   - Cuándo tienes que pedirlo tú con un casting (explícito) y qué se pierde.
 *   - La promoción de tipos en las operaciones y la división entera.
 *   - Cómo convertir texto en número y número en texto (que NO es casting).
 *
 * LA REGLA
 *   De un tipo PEQUEÑO a uno GRANDE → implícito: Java lo hace solo, no se pierde nada.
 *
 *       byte → short → int → long → float → double
 *                       ↑
 *                     char
 *
 *   De un tipo GRANDE a uno PEQUEÑO → explícito: hay que escribir (tipo) delante.
 *   Puede perderse información: los decimales o parte del número.
 *
 * @author José Manuel Martínez
 */
public class R5Casting {

    public static void main(String[] args) {

        // =====================================================================
        // 1. CASTING IMPLÍCITO (ampliación): automático y seguro
        // =====================================================================
        System.out.println("=== 1. Casting implícito ===");
        int entero = 7;
        long largo = entero;        // int → long
        double decimal = entero;    // int → double: 7 pasa a ser 7.0
        char letra = 'A';
        int codigo = letra;         // char → int: 65
        System.out.println("int 7 en un double: " + decimal);
        System.out.println("long: " + largo + " · char 'A' en un int: " + codigo);
        System.out.println();

        // =====================================================================
        // 2. CASTING EXPLÍCITO (reducción): (tipo) valor
        //    Sin él, el compilador da el error:
        //      incompatible types: possible lossy conversion from double to int
        // =====================================================================
        System.out.println("=== 2. Casting explícito ===");
        double nota = 7.99;
        // int notaMal = nota;          → error: possible lossy conversion
        int notaEntera = (int) nota;    // TRUNCA: quita los decimales, no redondea
        System.out.println("(int) 7.99 = " + notaEntera);             // 7
        System.out.println("(int) -3.99 = " + (int) -3.99);           // -3: también trunca
        System.out.println("(char) 66 = " + (char) 66);               // B
        System.out.println("(byte) 200 = " + (byte) 200);             // -56: no cabe (desbordamiento)
        // Si lo que quieres es REDONDEAR, usa Math.round (devuelve un long):
        System.out.println("Math.round(7.99) = " + Math.round(nota)); // 8
        System.out.println("Math.round(7.5) = " + Math.round(7.5));   // 8
        System.out.println();

        // =====================================================================
        // 3. PROMOCIÓN EN LAS OPERACIONES
        //    En una operación, el resultado es del tipo más grande de los
        //    operandos. Y byte, short y char se convierten SIEMPRE a int antes
        //    de operar.
        // =====================================================================
        System.out.println("=== 3. Promoción de tipos ===");
        int unidades = 3;
        double precio = 2.5;
        double total = unidades * precio;   // int * double → double
        System.out.println("3 * 2.5 = " + total);
        byte x = 10;
        byte y = 20;
        // byte suma = x + y;    → error: x + y es un int (possible lossy conversion from int to byte)
        int suma = x + y;        // correcto
        byte sumaByte = (byte) (x + y);   // también correcto, con casting
        System.out.println("byte + byte se guarda en int: " + suma + " · o con casting: " + sumaByte);
        // Los operadores compuestos (+=, -=, *=…) hacen el casting solos:
        x += 5;                  // equivale a x = (byte) (x + 5)
        System.out.println("x += 5 → " + x);
        System.out.println();

        // =====================================================================
        // 4. LA DIVISIÓN ENTERA Y DÓNDE PONER EL CASTING
        //    int / int da int: se pierden los decimales.
        //    El casting tiene que aplicarse ANTES de dividir.
        // =====================================================================
        System.out.println("=== 4. División entera ===");
        int a = 7;
        int b = 2;
        System.out.println("7 / 2 = " + (a / b));                        // 3
        System.out.println("(double) 7 / 2 = " + ((double) a / b));      // 3.5  BIEN
        System.out.println("(double) (7 / 2) = " + (double) (a / b));    // 3.0  MAL: ya se dividió
        System.out.println("7.0 / 2 = " + (7.0 / 2));                    // 3.5
        double media = (a + b) / 2;     // ERROR LÓGICO: 9 / 2 = 4, luego 4.0
        double mediaBien = (a + b) / 2.0;
        System.out.println("Media mal: " + media + " · media bien: " + mediaBien);
        System.out.println();

        // =====================================================================
        // 5. TEXTO ↔ NÚMERO: esto NO es casting
        //    Un String no se puede convertir en número con (int):
        //      int n = (int) "42";  → incompatible types: String cannot be converted to int
        //    Se usan los métodos de las clases envoltorio.
        // =====================================================================
        System.out.println("=== 5. Texto y números ===");
        int edad = Integer.parseInt("19");          // String → int
        double altura = Double.parseDouble("1.75"); // String → double (con punto)
        String textoEdad = String.valueOf(edad);    // int → String
        String textoAltura = "" + altura;           // double → String (concatenando)
        System.out.println("edad + 1 = " + (edad + 1));                  // 20: es un número
        System.out.println("textoEdad + 1 = " + textoEdad + 1);           // 191: es un texto
        System.out.println("textoAltura = " + textoAltura);
        // Si el texto no es un número válido, el programa se detiene:
        // Integer.parseInt("12a");  → NumberFormatException: For input string: "12a"
    }
}

/*
 * PRUEBA TÚ
 *   1. ¿Qué valor tiene (int) 9.99 + (int) 0.99? ¿Y (int) (9.99 + 0.99)?
 *   2. Calcula la media de tres notas enteras (7, 8 y 8) para que dé 7.666…
 *      Prueba a poner el casting en tres sitios distintos y compara.
 *   3. Convierte el texto "250" en número, súmale 10 y muestra 260.
 *   4. ¿Por qué short s = 10; s = s * 2; no compila y s *= 2; sí?
 */
