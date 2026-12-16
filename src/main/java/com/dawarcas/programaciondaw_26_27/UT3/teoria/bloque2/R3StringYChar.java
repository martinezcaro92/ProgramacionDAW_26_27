package com.dawarcas.programaciondaw_26_27.UT3.teoria.bloque2;

/**
 * UT3 · Bloque 2 · Tipos de datos primitivos
 * Recurso 3 · Diferencias entre String y char
 *
 * QUÉ VAS A APRENDER
 *   - Qué diferencia hay entre un char y un String.
 *   - Por qué un char es, en el fondo, un número.
 *   - Cómo se comparan los textos (equals) y por qué no se usa ==.
 *   - Cómo pasar de char a String y al revés.
 *   - Los métodos más útiles de String y de Character.
 *
 * RESUMEN
 *                      char                       String
 *   ¿Qué es?           tipo primitivo             clase (objeto)
 *   Comillas           simples: 'A'               dobles: "A"
 *   Contenido          exactamente 1 carácter     0, 1 o muchos caracteres
 *   Vacío              no existe ('' es error)    sí: ""
 *   Comparar           con ==                     con equals()
 *   Métodos            no tiene (usa Character)   length(), charAt(), …
 *
 * @author José Manuel Martínez
 */
public class R3StringYChar {

    public static void main(String[] args) {

        // =====================================================================
        // 1. DECLARACIÓN
        // =====================================================================
        System.out.println("=== 1. char y String ===");
        char inicial = 'L';             // comillas simples, un solo carácter
        String nombre = "Lucía";        // comillas dobles, cualquier número de caracteres
        String unaLetra = "L";          // un String de una letra NO es un char
        String vacio = "";              // un String puede estar vacío
        // char vacioMal = '';          → empty character literal
        // char dosLetras = 'Lu';       → unclosed character literal
        // char conDobles = "L";        → incompatible types: String cannot be converted to char
        System.out.println("inicial = " + inicial + " · nombre = " + nombre);
        System.out.println("unaLetra = " + unaLetra + " · longitud de vacio = " + vacio.length());
        System.out.println();

        // =====================================================================
        // 2. UN char ES UN NÚMERO (su código Unicode)
        //    Cada carácter tiene un código: 'A' es 65, 'B' 66, 'a' 97…
        //    Por eso se puede operar con ellos como si fueran enteros.
        // =====================================================================
        System.out.println("=== 2. Un char es un número ===");
        char a = 'A';
        System.out.println("Código de 'A': " + (int) a);           // 65
        System.out.println("'A' + 1 = " + (a + 1));                // 66: char + int da int
        System.out.println("(char) ('A' + 1) = " + (char) (a + 1)); // B
        System.out.println("Minúscula de 'A': " + (char) (a + 32)); // a: las minúsculas están 32 posiciones después
        // ¡CUIDADO! Dos char con + se SUMAN como números, no se unen:
        System.out.println("'a' + 'b' = " + ('a' + 'b'));          // 195 (97 + 98)
        System.out.println("\"\" + 'a' + 'b' = " + "" + 'a' + 'b'); // ab: al empezar con un String, se unen
        System.out.println();

        // =====================================================================
        // 3. COMPARAR: char con ==, String con equals()
        //    String es una clase: == compara si son EL MISMO objeto en memoria,
        //    no si tienen el mismo contenido. Por eso a veces funciona y a veces no.
        // =====================================================================
        System.out.println("=== 3. Comparar ===");
        char c1 = 'x';
        char c2 = 'x';
        System.out.println("c1 == c2: " + (c1 == c2));                     // true
        String s1 = "hola";
        String s2 = new String("hola");     // fuerza a crear otro objeto con el mismo texto
        System.out.println("s1 == s2: " + (s1 == s2));                     // false ¡aunque el texto es igual!
        System.out.println("s1.equals(s2): " + s1.equals(s2));             // true
        System.out.println("equalsIgnoreCase: " + "HOLA".equalsIgnoreCase(s1)); // true: ignora mayúsculas
        System.out.println();

        // =====================================================================
        // 4. CONVERTIR ENTRE char Y String
        // =====================================================================
        System.out.println("=== 4. Conversiones ===");
        String desdeChar = String.valueOf(inicial);    // char → String
        String desdeChar2 = "" + inicial;              // char → String (concatenando)
        char primera = nombre.charAt(0);               // String → char (posición 0)
        char ultima = nombre.charAt(nombre.length() - 1);
        // String mal = inicial;   → incompatible types: char cannot be converted to String
        System.out.println(desdeChar + " " + desdeChar2 + " · primera = " + primera + " · última = " + ultima);
        System.out.println();

        // =====================================================================
        // 5. MÉTODOS DE String (los más usados)
        //    Las posiciones de un String empiezan en 0, igual que en los arrays.
        //    Un String es INMUTABLE: los métodos devuelven un String nuevo y el
        //    original no cambia.
        // =====================================================================
        System.out.println("=== 5. Métodos de String ===");
        String frase = "  Programación en Java  ";
        String texto = frase.strip();                  // quita los espacios de los extremos
        System.out.println("[" + frase + "] → strip() → [" + texto + "]");
        System.out.println("length(): " + texto.length());                  // 20
        System.out.println("charAt(3): " + texto.charAt(3));                // g
        System.out.println("toUpperCase(): " + texto.toUpperCase());
        System.out.println("toLowerCase(): " + texto.toLowerCase());
        System.out.println("indexOf(\"Java\"): " + texto.indexOf("Java"));  // 16
        System.out.println("contains(\"en\"): " + texto.contains("en"));    // true
        System.out.println("substring(0, 12): " + texto.substring(0, 12)); // Programación (de 0 a 11)
        System.out.println("replace(\"Java\", \"Python\"): " + texto.replace("Java", "Python"));
        System.out.println("isEmpty() de \"\": " + "".isEmpty() + " · isBlank() de \"  \": " + "  ".isBlank());
        System.out.println("repeat(3) de \"ab\": " + "ab".repeat(3));
        texto.toUpperCase();                           // no se guarda el resultado…
        System.out.println("texto sigue igual: " + texto); // …así que texto no cambia
        System.out.println();

        // =====================================================================
        // 6. MÉTODOS DE Character (char no tiene métodos propios)
        // =====================================================================
        System.out.println("=== 6. Métodos de Character ===");
        char simbolo = '7';
        System.out.println("isDigit('7'): " + Character.isDigit(simbolo));         // true
        System.out.println("isLetter('7'): " + Character.isLetter(simbolo));       // false
        System.out.println("toUpperCase('q'): " + Character.toUpperCase('q'));     // Q
        System.out.println("isWhitespace(' '): " + Character.isWhitespace(' '));   // true
        // '7' no es el número 7: es el carácter de código 55.
        System.out.println("(int) '7' = " + (int) simbolo + " · getNumericValue('7') = "
                + Character.getNumericValue(simbolo));                              // 55 y 7
    }
}

/*
 * PRUEBA TÚ
 *   1. ¿Qué muestra System.out.println('J' + 'a' + "va")? ¿Y "J" + 'a' + 'v' + 'a'?
 *   2. Con charAt y toUpperCase, muestra la inicial de tu nombre en mayúscula
 *      aunque el nombre esté escrito en minúsculas.
 *   3. Comprueba si "DAW" y "daw" son iguales con equals y con equalsIgnoreCase.
 *   4. Muestra las tres primeras letras de "Desarrollo" con substring.
 */
