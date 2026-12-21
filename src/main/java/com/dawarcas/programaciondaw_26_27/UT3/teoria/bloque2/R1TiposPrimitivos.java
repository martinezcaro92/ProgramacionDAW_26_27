package com.dawarcas.programaciondaw_26_27.UT3.teoria.bloque2;

/**
 * UT3 · Bloque 2 · Tipos de datos primitivos
 * Recurso 1 · Los 8 tipos primitivos, sus límites y sus literales
 *
 * QUÉ VAS A APRENDER
 *   - Cuáles son los 8 tipos primitivos de Java y para qué sirve cada uno.
 *   - Cuánto ocupan y qué valores mínimo y máximo admiten.
 *   - Cómo se escriben sus valores en el código (literales).
 *   - Cómo elegir el tipo adecuado para cada dato.
 *
 * LOS 8 TIPOS PRIMITIVOS
 *   Enteros     byte (8 bits) · short (16) · int (32) · long (64)
 *   Decimales   float (32) · double (64)
 *   Carácter    char (16): un solo carácter Unicode
 *   Lógico      boolean: true o false
 *   Se llaman «primitivos» porque guardan directamente el valor. String NO es
 *   un tipo primitivo: es una clase (lo verás en el recurso R3StringYChar).
 *
 * CÓMO USARLO
 *   Ejecútalo con Mayús + F6: la primera tabla de la salida la calcula Java
 *   con las constantes MIN_VALUE y MAX_VALUE de cada tipo.
 *
 * @author José Manuel Martínez
 */
public class R1TiposPrimitivos {

    public static void main(String[] args) {

        // =====================================================================
        // 1. RANGO DE CADA TIPO
        //    Cada tipo primitivo tiene una clase «envoltorio» (Byte, Short,
        //    Integer…) con las constantes MIN_VALUE y MAX_VALUE.
        //    %-8s: texto en 8 posiciones a la izquierda · %24s: 24 a la derecha.
        // =====================================================================
        System.out.println("=== 1. Rango de los tipos primitivos ===");
        System.out.printf("%-8s%6s%24s%24s%n", "Tipo", "Bits", "Mínimo", "Máximo");
        System.out.printf("%-8s%6d%24d%24d%n", "byte", 8, Byte.MIN_VALUE, Byte.MAX_VALUE);
        System.out.printf("%-8s%6d%24d%24d%n", "short", 16, Short.MIN_VALUE, Short.MAX_VALUE);
        System.out.printf("%-8s%6d%24d%24d%n", "int", 32, Integer.MIN_VALUE, Integer.MAX_VALUE);
        System.out.printf("%-8s%6d%24d%24d%n", "long", 64, Long.MIN_VALUE, Long.MAX_VALUE);
        // Para float y double se usa %s: así se ven en notación científica.
        // E38 significa «por 10 elevado a 38». MIN_VALUE es el positivo más pequeño.
        System.out.printf("%-8s%6d%24s%24s%n", "float", 32, Float.MIN_VALUE, Float.MAX_VALUE);
        System.out.printf("%-8s%6d%24s%24s%n", "double", 64, Double.MIN_VALUE, Double.MAX_VALUE);
        // char guarda el código Unicode del carácter: va de 0 a 65535.
        System.out.printf("%-8s%6d%24d%24d%n", "char", 16,
                (int) Character.MIN_VALUE, (int) Character.MAX_VALUE);
        System.out.printf("%-8s%6s%24s%24s%n", "boolean", "-", "false", "true");
        System.out.println();

        // =====================================================================
        // 2. LITERALES: CÓMO SE ESCRIBEN LOS VALORES EN EL CÓDIGO
        // =====================================================================
        System.out.println("=== 2. Literales ===");
        int edad = 19;                  // un número entero sin más es int
        long poblacion = 8_200_000_000L;// L al final: literal long (el número no cabe en int)
                                        // los _ solo ayudan a leer: no cambian el valor
        double precio = 19.99;          // un número con decimales sin más es double
        float temperatura = 21.5f;      // f al final: literal float
        double distancia = 1.5e3;       // notación científica: 1,5 × 10³ = 1500.0
        char letra = 'Z';               // char: UN carácter entre comillas SIMPLES
        boolean aprobado = true;        // boolean: true o false (sin comillas)
        int colorRojo = 0xFF;           // hexadecimal (base 16): 255
        int mascara = 0b1010;           // binario (base 2): 10

        System.out.println("edad = " + edad);
        System.out.println("poblacion = " + poblacion);
        System.out.println("precio = " + precio + " · temperatura = " + temperatura);
        System.out.println("distancia = " + distancia);
        System.out.println("letra = " + letra + " · aprobado = " + aprobado);
        System.out.println("0xFF = " + colorRojo + " · 0b1010 = " + mascara);
        System.out.println();

        // =====================================================================
        // 3. DECLARAR, ASIGNAR E INFERIR EL TIPO
        // =====================================================================
        System.out.println("=== 3. Declaración y asignación ===");
        int unidades;               // declaración: se reserva espacio para un int
        unidades = 3;               // asignación: se le da un valor
        int stock = 10, minimo = 2; // varias variables del mismo tipo en una línea
        // Una variable local debe tener valor antes de usarla. Si quitas las //
        // de las dos líneas siguientes: variable sinValor might not have been initialized
        // int sinValor;
        // System.out.println(sinValor);

        // var (desde Java 10): el compilador deduce el tipo a partir del valor.
        // Solo vale para variables locales con valor inicial. El tipo sigue siendo
        // fijo: cantidad es un int para siempre.
        var cantidad = 5;           // int
        var importe = 12.5;         // double
        System.out.println("unidades = " + unidades + " · stock = " + stock + " · minimo = " + minimo);
        System.out.println("cantidad = " + cantidad + " · importe = " + importe);
        System.out.println();

        // =====================================================================
        // 4. ¿QUÉ TIPO ELIJO?
        //    - Números enteros: int. Si no cabe (más de 2.147 millones): long.
        //      byte y short solo cuando hay que ahorrar memoria (miles de datos).
        //    - Números con decimales: double. float tiene menos precisión.
        //    - Dinero en aplicaciones reales: BigDecimal (los double no son exactos;
        //      lo verás en el recurso R2Desbordamiento).
        //    - Un solo carácter: char. Un texto (aunque sea de una letra): String.
        //    - Sí / no: boolean.
        // =====================================================================
        System.out.println("=== 4. ¿Qué tipo elijo? ===");
        System.out.println("Número de alumnos    → int");
        System.out.println("Población mundial    → long");
        System.out.println("Nota media           → double");
        System.out.println("Letra del DNI        → char");
        System.out.println("¿Ha aprobado?        → boolean");
        System.out.println("Nombre del alumno    → String (no es primitivo)");
    }
}

/*
 * PRUEBA TÚ
 *   1. Declara long habitantes = 3000000000; sin la L. ¿Qué error aparece? ¿Por qué?
 *   2. Declara float pi = 3.14; sin la f. Lee el error y corrígelo de dos formas.
 *   3. Muestra el valor de 0x1F y de 0b1111. Comprueba el resultado a mano.
 *   4. Elige el tipo de: número de páginas de un libro, peso en kg, inicial del
 *      nombre, ¿tiene carné de conducir?, segundos desde el año 1970.
 */
