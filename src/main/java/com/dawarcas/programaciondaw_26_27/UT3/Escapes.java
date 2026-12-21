package com.dawarcas.programaciondaw_26_27.UT3;

/**
 * UT3 · Introducción a estructuras de datos (RA6)
 * Bloque 1 · Mi primer programa en Java
 * Ejercicio 1.7 · Caracteres especiales (Básico · NetBeans · Nuevo)
 *
 * ENUNCIADO
 *   Crea la clase Escapes que muestre exactamente la salida siguiente. Las dos
 *   últimas líneas deben salir de un único println.
 *
 *     Ella dijo: "Me encanta Java"
 *     Ruta del proyecto: C:\Usuarios\DAW\UT3
 *     Módulo    Horas
 *     Programación    240
 *
 *   Pista: necesitarás las secuencias \", \\, \t y \n.
 *
 * QUÉ SE PRACTICA
 *   Las secuencias de escape: caracteres que no se pueden escribir tal cual
 *   dentro de un texto entre comillas.
 *     \"  comilla doble     \\  barra invertida
 *     \t  tabulador         \n  salto de línea
 *
 * SALIDA REAL DE ESTE PROGRAMA
 *   Ella dijo: "Me encanta Java"
 *   Ruta del proyecto: C:\Usuarios\DAW\UT3
 *   Modulo[TAB]Horas
 *   Programacion[TAB]240
 *
 *   En el código, cada barra de la ruta se escribe doble (\\) y en pantalla
 *   aparece una sola. Los textos de las variables se han escrito sin tildes;
 *   con tildes (Módulo, Programación) la salida sería idéntica a la pedida.
 *
 * @author José Manuel Martínez
 */
public class Escapes {
    public static void main(String[] args) {
        // Textos y número de la tabla final, guardados en variables.
        String t1 = "Modulo";
        String t2 = "Horas";
        String t3 = "Programacion";
        int h = 240;

        // Línea 1: \" permite escribir comillas dentro de un texto sin cerrarlo.
        System.out.println("Ella dijo: \"Me encanta Java\"");
        // Línea 2: \\ escribe UNA barra invertida (la barra sola inicia un escape).
        System.out.println("Ruta del proyecto: C:\\Usuarios\\DAW\\UT3");
        // Líneas 3 y 4 con un único println: \t separa las columnas y
        // \n salta de línea en mitad del texto.
        System.out.println(t1 + "\t" + t2 + "\n" + t3 + "\t" + h);
    }
}
