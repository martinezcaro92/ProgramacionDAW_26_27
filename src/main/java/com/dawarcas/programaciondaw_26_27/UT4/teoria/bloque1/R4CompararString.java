package com.dawarcas.programaciondaw_26_27.UT4.teoria.bloque1;

/**
 * UT4 · Bloque 1 · Estructuras condicionales
 * Recurso 4 · Por qué los String se comparan con equals y no con ==
 *
 * QUÉ VAS A APRENDER
 *   - Qué guarda realmente una variable de tipo String.
 *   - Qué compara == y qué compara equals.
 *   - Por qué == «a veces funciona» y por qué no hay que fiarse.
 *   - Otras comparaciones: equalsIgnoreCase, compareTo, isEmpty e isBlank.
 *
 * LA IDEA CLAVE
 *   Una variable de tipo primitivo (int, double, char…) guarda el VALOR.
 *   Una variable de tipo String guarda una REFERENCIA: la dirección de memoria
 *   donde está el texto (el objeto).
 *
 *       int a = 5;            a  → [ 5 ]
 *       String s = "hola";    s  → ( dirección 0x1A ) ──→ objeto "hola"
 *
 *   ==       compara lo que guardan las variables. Con String compara las
 *            DIRECCIONES: «¿son el mismo objeto?»
 *   equals   compara el CONTENIDO: «¿tienen el mismo texto?»
 *
 *   Dos textos iguales pueden estar en dos objetos distintos, en direcciones
 *   distintas. Entonces equals da true y == da false.
 *
 * @author José Manuel Martínez
 */
public class R4CompararString {

    public static void main(String[] args) {

        // =====================================================================
        // 1. POR QUÉ == «A VECES FUNCIONA»
        //    Java guarda los textos escritos entre comillas en el código
        //    (literales) en una zona especial y los REUTILIZA: si dos variables
        //    tienen el mismo literal, apuntan al mismo objeto. Por eso == da true…
        // =====================================================================
        System.out.println("=== 1. Literales: == parece funcionar ===");
        String s1 = "Java";
        String s2 = "Java";
        System.out.println("s1 == s2:      " + (s1 == s2));          // true: mismo objeto
        System.out.println("s1.equals(s2): " + s1.equals(s2));       // true
        System.out.println();

        // =====================================================================
        // 2. …PERO FALLA CON TEXTOS CREADOS AL EJECUTAR EL PROGRAMA
        //    Los textos que se construyen mientras el programa se ejecuta (al
        //    concatenar variables, al leer con Scanner, al usar substring,
        //    toUpperCase…) son objetos NUEVOS, aunque su contenido sea igual.
        // =====================================================================
        System.out.println("=== 2. Textos construidos: == falla ===");
        String parte = "Ja";
        String s3 = parte + "va";                // se construye al ejecutar: "Java"
        String s4 = "JAVA".toLowerCase();        // "java"
        String s5 = new String("Java");          // se fuerza un objeto nuevo
        System.out.println("s3 = " + s3 + " · s1 == s3:      " + (s1 == s3));       // false
        System.out.println("s3 = " + s3 + " · s1.equals(s3): " + s1.equals(s3));    // true
        System.out.println("s4 == \"java\":      " + (s4 == "java"));                // false
        System.out.println("s4.equals(\"java\"): " + s4.equals("java"));             // true
        System.out.println("s1 == s5:      " + (s1 == s5));                          // false
        System.out.println("s1.equals(s5): " + s1.equals(s5));                       // true
        // El caso más habitual: un texto leído con Scanner es siempre un objeto
        // nuevo. if (respuesta == "si") NUNCA se cumplirá aunque el usuario
        // escriba «si». Hay que escribir if (respuesta.equals("si")).
        System.out.println();

        // =====================================================================
        // 3. EJEMPLO CON if: comprobar una contraseña
        // =====================================================================
        System.out.println("=== 3. Comprobar una contraseña ===");
        final String CLAVE = "daw2026";
        int curso = 2026;
        String escrita = "daw" + curso;          // simula lo que escribe el usuario
        if (escrita == CLAVE) {
            System.out.println("Con ==:     acceso concedido");
        } else {
            System.out.println("Con ==:     acceso DENEGADO (¡aunque la clave es correcta!)");
        }
        if (escrita.equals(CLAVE)) {
            System.out.println("Con equals: acceso concedido");
        } else {
            System.out.println("Con equals: acceso denegado");
        }
        System.out.println();

        // =====================================================================
        // 4. OTRAS FORMAS DE COMPARAR TEXTOS
        // =====================================================================
        System.out.println("=== 4. Otras comparaciones ===");
        String respuesta = "SI";
        // Sin distinguir mayúsculas y minúsculas:
        System.out.println("\"SI\".equalsIgnoreCase(\"si\"): " + respuesta.equalsIgnoreCase("si"));

        // Orden alfabético con compareTo: devuelve un número
        //   negativo → el primero va ANTES · 0 → son iguales · positivo → va DESPUÉS
        // Los textos no se pueden comparar con < o >:
        //   if ("Ana" < "Luis")  → bad operand types for binary operator '<'
        String nombre1 = "Ana";
        String nombre2 = "Luis";
        int orden = nombre1.compareTo(nombre2);
        System.out.println("\"Ana\".compareTo(\"Luis\") = " + orden);
        if (orden < 0) {
            System.out.println(nombre1 + " va antes que " + nombre2);
        } else if (orden > 0) {
            System.out.println(nombre1 + " va después que " + nombre2);
        } else {
            System.out.println("Son el mismo nombre");
        }

        // ¿Está vacío? isEmpty: sin caracteres · isBlank: vacío o solo espacios.
        String vacio = "";
        String espacios = "   ";
        System.out.println("\"\".isEmpty(): " + vacio.isEmpty()
                + " · \"   \".isEmpty(): " + espacios.isEmpty()
                + " · \"   \".isBlank(): " + espacios.isBlank());

        // TRUCO: escribir el literal delante. Si la variable valiera null,
        // variable.equals("x") detendría el programa (NullPointerException);
        // "x".equals(variable) simplemente da false.
        String sinValor = null;
        System.out.println("\"si\".equals(null): " + "si".equals(sinValor));
        System.out.println();

        // =====================================================================
        // RESUMEN
        //   Tipos primitivos (int, double, char, boolean…)  → ==
        //   String (y cualquier objeto)                      → equals
        //   Sin mayúsculas/minúsculas                        → equalsIgnoreCase
        //   Orden alfabético                                 → compareTo
        // =====================================================================
    }
}

/*
 * PRUEBA TÚ
 *   1. Lee con Scanner una respuesta y compárala con "si" usando == y equals.
 *      Escribe «si» al ejecutar. ¿Qué comparación funciona?
 *   2. Haz que el programa acepte «si», «Si», «SI» y «sI» con un solo método.
 *   3. Ordena alfabéticamente dos apellidos con compareTo y muéstralos en orden.
 *   4. ¿Qué da "Zoe".compareTo("ana")? ¿Por qué Zoe va antes? (Pista: códigos
 *      de las mayúsculas y las minúsculas, UT3.)
 */
