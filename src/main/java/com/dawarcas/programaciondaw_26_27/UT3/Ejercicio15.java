package com.dawarcas.programaciondaw_26_27.UT3;

/**
 * UT3 · Introducción a estructuras de datos (RA6)
 * Bloque 1 · Mi primer programa en Java
 * Ejercicio 1.5 · Caza de errores (Medio · Papel + NetBeans · Visto en clase)
 *
 * ENUNCIADO
 *   1  public class Errores {
 *   2      public static void main(String[] args) {
 *   3          system.out.println("Hola");
 *   4          System.out.println("Adiós);
 *   5          System.out.println("Fin")
 *   6      }
 *
 *   1. El programa tiene 4 errores. Encuéntralos en papel e indica la línea
 *      y el tipo de error.
 *   2. Cópialo en NetBeans y anota el mensaje que da cada error.
 *   3. Corrígelo hasta que funcione.
 *
 * SOLUCIÓN (apartados 1 y 2)
 *   Línea 3: system en minúscula. Java distingue mayúsculas y minúsculas.
 *            Mensaje: package system does not exist (Java cree que
 *            «system» es el nombre de un paquete).
 *            Este error solo aparece cuando se han corregido los otros
 *            tres: el compilador avisa primero de los errores de escritura
 *            (sintaxis) y después de los de significado.
 *   Línea 4: falta cerrar la comilla del texto.
 *            Mensaje: unclosed string literal.
 *   Línea 5: falta el punto y coma al final de la sentencia.
 *            Mensaje: ';' expected.
 *   Final:   falta la llave que cierra la clase.
 *            Mensaje: reached end of file while parsing.
 *
 *   Apartado 3: el código de abajo es la versión corregida.
 *
 * SALIDA ESPERADA
 *   Hola
 *   Adiós
 *   Fin
 *
 * @author José Manuel Martínez
 */
public class Ejercicio15 {

    public static void main(String[] args) {
        System.out.println("Hola");     // Línea 3 corregida: System con S mayúscula
        System.out.println("Adiós");    // Línea 4 corregida: comilla de cierre
        System.out.println("Fin");      // Línea 5 corregida: punto y coma
    }
}   // Llave de cierre de la clase que faltaba
