package com.dawarcas.programaciondaw_26_27.UT3;

/**
 * UT3 · Introducción a estructuras de datos (RA6)
 * Bloque 1 · Mi primer programa en Java
 * Ejercicio 1.4 · Mi ficha en NetBeans (Básico · NetBeans · Visto en clase)
 *
 * ENUNCIADO
 *   1. Crea la clase FichaAlumno.
 *   2. Muestra en líneas separadas tu nombre, el ciclo y el centro.
 *   3. Muestra con printf la línea «Horas del módulo: 240».
 *   4. Ejecuta con F6 y localiza la salida en la ventana Output.
 *   5. Añade un comentario Javadoc con tu nombre como autor.
 *
 * SOLUCIÓN
 *   - Apartado 2: tres println, uno por dato.
 *   - Apartado 3: printf con el marcador %d (número entero) y %n (salto de línea).
 *   - Apartado 4: para ejecutar solo este fichero se usa Mayús + F6 (Run File).
 *   - Apartado 5: este mismo comentario es el Javadoc; la etiqueta de autor
 *     está en la última línea.
 *
 * SALIDA ESPERADA
 *   Nombre: Lucía García
 *   Ciclo: CFGS Desarrollo de Aplicaciones Web
 *   Centro: IES Ramón Arcas Meca
 *   Horas del módulo: 240
 *
 * @author José Manuel Martínez
 */
public class Ejercicio14 {

    public static void main(String[] args) {
        // Apartado 2: un dato por línea.
        System.out.println("Nombre: Lucía García");
        System.out.println("Ciclo: CFGS Desarrollo de Aplicaciones Web");
        System.out.println("Centro: IES Ramón Arcas Meca");
        // Apartado 3: %d se sustituye por el entero 240 y %n salta de línea.
        System.out.printf("Horas del módulo: %d%n", 240);
    }
}
